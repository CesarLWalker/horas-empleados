package com.pesguicom.backend.registrohoras.dto;

import com.pesguicom.backend.empleado.Empleado;
import com.pesguicom.backend.registrohoras.RegistroHoras;
import com.pesguicom.backend.registrohoras.SueldoCalculator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.ZoneOffset;

@Component
public class RegistroHorasMapper {
    private final SueldoCalculator calculator;

    public RegistroHorasMapper(SueldoCalculator calculator) {
        this.calculator = calculator;
    }

    public RegistroHoras toEntity(RegistroHorasRequest request, Empleado empleado) {
        RegistroHoras registroHoras = new RegistroHoras();
        registroHoras.setEmpleado(empleado);
        registroHoras.setFecha(request.fecha());
        registroHoras.setHorasNormales(request.horasNormales());
        registroHoras.setHorasExtra(request.horasExtra());
        registroHoras.setObservaciones(request.observaciones());
        return registroHoras;
    }

    public void apply(RegistroHorasRequest request, RegistroHoras registroHoras, Empleado empleado) {
        registroHoras.setEmpleado(empleado);
        registroHoras.setFecha(request.fecha());
        registroHoras.setHorasNormales(request.horasNormales());
        registroHoras.setHorasExtra(request.horasExtra());
        registroHoras.setObservaciones(request.observaciones());
    }

    public RegistroHorasResponse toResponse(RegistroHoras registroHoras) {
        Empleado empleado = registroHoras.getEmpleado();
        BigDecimal sueldo = calculator.sueldoDelDia(
                empleado.getSueldoDiario(), registroHoras.getHorasNormales(), registroHoras.getHorasExtra()
        );
        return new RegistroHorasResponse(
                registroHoras.getId(),
                empleado.getId(),
                empleado.getNombre() + " " + empleado.getApellidos(),
                registroHoras.getFecha(),
                registroHoras.getHorasNormales(),
                registroHoras.getHorasExtra(),
                sueldo,
                registroHoras.getObservaciones(),
                registroHoras.getCreatedAt() == null ? null : registroHoras.getCreatedAt().toInstant(ZoneOffset.UTC),
                registroHoras.getUpdated_at() == null ? null : registroHoras.getUpdated_at().toInstant(ZoneOffset.UTC)
        );
    }
}
