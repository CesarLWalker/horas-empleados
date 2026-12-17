package com.pesguicom.backend.registrohoras.dto;

import java.math.BigDecimal;

public record ResumenMensualResponse(
        Long empleadoId,
        String empleadoNombreCompleto,
        int year,
        int mes,
        long diasTrabajados,
        BigDecimal totalHorasNormales,
        BigDecimal totalHorasExtra,
        BigDecimal totalSueldo
) {
}
