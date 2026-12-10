package com.pesguicom.backend.empleado.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public record EmpleadoResponse(
        Long id,
        String nombre,
        String apellidos,
        String documento,
        String email,
        String celular,
        Long puestoId,
        String puestoNombre,
        BigDecimal sueldoDiario,
        LocalDate fechaIngreso,
        boolean activo,
        Instant createdAt,
        Instant updatedAt
) {
}
