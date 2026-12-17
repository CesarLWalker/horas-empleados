package com.pesguicom.backend.registrohoras.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public record RegistroHorasResponse(
        Long id,
        Long empleadoId,
        String empleadoNombreCompleto,
        LocalDate fecha,
        BigDecimal horasNormales,
        BigDecimal horasExtra,
        BigDecimal sueldoDelDia,
        String observaciones,
        Instant createdAt,
        Instant updatedAt
) {
}
