package com.pesguicom.backend.empleado;

import com.pesguicom.backend.common.exception.BusinessException;
import com.pesguicom.backend.common.exception.ResourceNotFoundException;
import com.pesguicom.backend.empleado.dto.EmpleadoMapper;
import com.pesguicom.backend.empleado.dto.EmpleadoRequest;
import com.pesguicom.backend.empleado.dto.EmpleadoResponse;
import com.pesguicom.backend.puesto.Puesto;
import com.pesguicom.backend.puesto.PuestoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final PuestoRepository puestoRepository;
    private final EmpleadoMapper empleadoMapper;

    public EmpleadoService(EmpleadoRepository empleadoRepository, PuestoRepository puestoRepository, EmpleadoMapper empleadoMapper) {
        this.empleadoRepository = empleadoRepository;
        this.puestoRepository = puestoRepository;
        this.empleadoMapper = empleadoMapper;
    }

    @Transactional(readOnly = true)
    public List<EmpleadoResponse> listar(boolean soloActivos) {
        List<Empleado> empleados = soloActivos
                ? empleadoRepository.findByActivoTrue()
                : empleadoRepository.findAll();
        return empleados.stream().map(empleadoMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public EmpleadoResponse obtener(Long id) {
        return empleadoMapper.toResponse(findEmpleado(id));
    }

    public EmpleadoResponse crear(EmpleadoRequest req) {

        if (empleadoRepository.existsByDocumento(req.documento().trim().toUpperCase())) {
            throw new BusinessException(("Ya existe un empleado con el documento: " + req.documento()));
        }

        if (req.email() != null && empleadoRepository.existsByEmail(req.email().trim().toLowerCase())) {
            throw new BusinessException("Ya existe un empleado con el email: " + req.email());
        }

        Puesto puesto = findPuesto(req.puestoId());
        Empleado nuevo = empleadoMapper.toEntity(req, puesto);
        return empleadoMapper.toResponse(empleadoRepository.save(nuevo));
    }

    public EmpleadoResponse actualizar(Long id, EmpleadoRequest req) {
        Empleado existente = findEmpleado(id);
        String documentoNuevo = req.documento().trim().toUpperCase();

        if (!existente.getDocumento().equals(documentoNuevo) && empleadoRepository.existsByDocumento(documentoNuevo)) {
            throw new BusinessException("El documento " + req.documento() + " ya está en uso");
        }

        if (req.email() != null) {
            String emailNuevo = req.email().trim().toLowerCase();
            if (!emailNuevo.equals(existente.getEmail()) && empleadoRepository.existsByEmail(emailNuevo)) {
                throw new BusinessException("El email " + req.email() + " ya está en uso");
            }
        }
        Puesto puesto = findPuesto(req.puestoId());
        empleadoMapper.apply(req, existente, puesto);
        return empleadoMapper.toResponse(empleadoRepository.save(existente));
    }

    public void eliminar(Long id) {
        Empleado e = findEmpleado(id);
        // Soft delete: preservamos histórico de horas y auditoría
        e.setActivo(false);
        empleadoRepository.save(e);
    }

    private Empleado findEmpleado(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id: " + id));
    }

    private Puesto findPuesto(Long id) {
        Puesto puesto = puestoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Puesto no encontrado con id " + id));
        if (!puesto.isActivo()) {
            throw new BusinessException("El puesto " + puesto.getNombre() + " no está activo");
        }
        return puesto;
    }
}
