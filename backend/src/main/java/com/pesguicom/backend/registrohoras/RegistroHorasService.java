package com.pesguicom.backend.registrohoras;

import com.pesguicom.backend.common.exception.BusinessException;
import com.pesguicom.backend.common.exception.ResourceNotFoundException;
import com.pesguicom.backend.empleado.Empleado;
import com.pesguicom.backend.empleado.EmpleadoRepository;
import com.pesguicom.backend.registrohoras.dto.RegistroHorasMapper;
import com.pesguicom.backend.registrohoras.dto.RegistroHorasRequest;
import com.pesguicom.backend.registrohoras.dto.RegistroHorasResponse;
import com.pesguicom.backend.registrohoras.dto.ResumenMensualResponse;
import lombok.RequiredArgsConstructor;
import org.hibernate.sql.results.graph.collection.internal.BagInitializer;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RegistroHorasService {

    private final RegistroHorasRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final RegistroHorasMapper mapper;
    private final SueldoCalculator calculator;

    @Transactional(readOnly = true)
    public List<RegistroHorasResponse> listarPorFecha(LocalDate fecha) {
        return repository.findByFechaBetween(fecha, fecha).stream()
                .map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RegistroHorasResponse> listarPorEmpleadoYRango(
            Long empleadoId, LocalDate desde, LocalDate hasta) {
        return repository.findByEmpleadoIdAndFechaBetween(empleadoId, desde, hasta)
                .stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public RegistroHorasResponse obtener(Long id) {
        return mapper.toResponse(findRegistro(id));
    }

    public RegistroHorasResponse crear(RegistroHorasRequest request) {
        Empleado empleado = validarEmpleado(request.empleadoId());
        validarReglasHoras(request);

        if (repository.existsByEmpleadoIdAndFecha(request.empleadoId(), request.fecha())) {
            throw new BusinessException("" +
                    "Ya existe un registro para el empleado " + empleado.getId()
            + " en la fecha " + request.fecha());
        }
        RegistroHoras nuevo = mapper.toEntity(request, empleado);
        return mapper.toResponse(repository.save(nuevo));
    }

    public RegistroHorasResponse actualizar(Long id, RegistroHorasRequest request) {
        RegistroHoras existente = findRegistro(id);
        Empleado empleado = validarEmpleado(request.empleadoId());
        validarReglasHoras(request);

        boolean cambioEmpleadoOFecha = !existente.getEmpleado().getId().equals(request.empleadoId())
                || !existente.getFecha().equals(request.fecha());
        if (cambioEmpleadoOFecha && repository.existsByEmpleadoIdAndFecha(request.empleadoId(), request.fecha())) {
            throw new BusinessException("Ya existe un registro para el empleado " + request.empleadoId()
            + " en la fecha " + request.fecha());
        }
        mapper.apply(request, existente, empleado);
        return mapper.toResponse(repository.save(existente));
    }

    public void eliminar(Long id) {
        // Registro transaccional: hard delete es correcto aquí
        RegistroHoras registro = findRegistro(id);
        repository.delete(registro);
    }

    @Transactional(readOnly = true)
    public ResumenMensualResponse resumenMensual(Long empleadoId, int year, int mes) {
        Empleado empleado = validarEmpleado(empleadoId);
        YearMonth yearMonth = YearMonth.of(year, mes);
        LocalDate desde = yearMonth.atDay(1);
        LocalDate hasta = yearMonth.atEndOfMonth();

        List<RegistroHoras> registros = repository.findByEmpleadoIdAndFechaBetween(
                empleadoId, desde, hasta
        );
        BigDecimal totalNormales = BigDecimal.ZERO;
        BigDecimal totalExtra = BigDecimal.ZERO;
        BigDecimal totalSueldo = BigDecimal.ZERO;

        for (RegistroHoras registroHoras : registros) {
            totalNormales = totalNormales.add(registroHoras.getHorasNormales());
            totalExtra = totalExtra.add(registroHoras.getHorasExtra());
            totalSueldo = totalSueldo.add(calculator.sueldoDelDia(
                    empleado.getSueldoDiario(), registroHoras.getHorasNormales(), registroHoras.getHorasExtra()
            ));
        }

        return new ResumenMensualResponse(
                empleado.getId(),
                empleado.getNombre() + " " + empleado.getApellidos(),
                year, mes,
                registros.size(),
                totalNormales,
                totalExtra,
                totalSueldo
        );
    }

    private void validarReglasHoras(RegistroHorasRequest request) {
        BigDecimal jornada = BigDecimal.valueOf(calculator.getJornadaDiariaHoras());
        if (request.horasNormales().compareTo(jornada) > 0) {
            throw new BusinessException("Las horas normales no pueden superar la jornada diaria de "
            + calculator.getJornadaDiariaHoras() + " h."
            + "El exceso debe registrarse como horas extra.");
        }

        BigDecimal total = request.horasNormales().add(request.horasExtra());
        if (total.compareTo(new BigDecimal("24")) > 0) {
            throw new BusinessException("La suma de horas normales y extra no pueden superar 24");
        }
    }

    private Empleado validarEmpleado(Long empleadoId) {
        Empleado empleado = empleadoRepository.findById(empleadoId).orElseThrow(() ->
                new ResourceNotFoundException("Empleado no encontrado con id " + empleadoId));
        if (!empleado.isActivo()) {
            throw new BusinessException(
                    "El empleado " + empleado.getNombre() + " " + empleado.getApellidos()
            + " está inactivo; no admite nuevos registros de horas");
        }
        return empleado;
    }

    private RegistroHoras findRegistro(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
                "Registro de horas no encontrado con id " + id
        ));
    }
}
