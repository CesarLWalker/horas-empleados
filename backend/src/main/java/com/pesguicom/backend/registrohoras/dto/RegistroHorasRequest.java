package com.pesguicom.backend.registrohoras.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RegistroHorasRequest(

        @NotNull(message = "El empleado es obligatorio")
        Long empleadoId,

        @NotNull(message = "La fecha es obligatoria")
        @PastOrPresent(message = "No se pueden registrar horas futuras")
        LocalDate fecha,

        @NotNull(message = "Las horas normales son obligatorias")
        @DecimalMin(value = "0.00")
        @Digits(integer = 2, fraction = 2)
        BigDecimal horasNormales,

        @NotNull(message = "Las horas extras son obligatorias")
        @DecimalMin(value = "0.00")
        @Digits(integer = 2, fraction = 2)
        BigDecimal horasExtra,

        @Size(max = 500)
        String observaciones
) {
    @AssertTrue(message = "La suma de horas normales y extra no puede superar 24")
    public boolean isTotalHorasValido() {
        if (horasNormales == null || horasExtra == null)
            return true;

        return horasNormales.add(horasExtra).compareTo(new BigDecimal("24")) <= 0;
    }
}
