package com.pesguicom.backend.empleado.dto;

import com.pesguicom.backend.empleado.Empleado;
import com.pesguicom.backend.puesto.Puesto;
import org.springframework.stereotype.Component;

import java.time.ZoneOffset;

@Component
public class EmpleadoMapper {

    public Empleado toEntity(EmpleadoRequest req, Puesto puesto) {
        Empleado e = new Empleado();
        apply(req, e, puesto);
        return e;
    }

    public void apply(EmpleadoRequest req, Empleado e, Puesto puesto) {
        e.setNombre(req.nombre().trim());
        e.setApellidos(req.apellidos().trim());
        e.setDocumento(req.documento().trim().toUpperCase());
        e.setEmail(req.email() == null ? null : req.email().trim().toLowerCase());
        e.setCelular(req.celular());
        e.setPuesto(puesto);
        e.setSueldoDiario(req.sueldoDiario());
        e.setFechaIngreso(req.fechaIngreso());
        e.setActivo(req.activo() == null || req.activo());
    }

    public EmpleadoResponse toResponse(Empleado e) {
        return new EmpleadoResponse(
                e.getId(),
                e.getNombre(),
                e.getApellidos(),
                e.getDocumento(),
                e.getEmail(),
                e.getCelular(),
                e.getPuesto().getId(),
                e.getPuesto().getNombre(),
                e.getSueldoDiario(),
                e.getFechaIngreso(),
                e.isActivo(),
                e.getCreatedAt() == null ? null : e.getCreatedAt().toInstant(ZoneOffset.UTC),
                e.getUpdated_at() == null ? null : e.getUpdated_at().toInstant(ZoneOffset.UTC)
        );
    }
}
