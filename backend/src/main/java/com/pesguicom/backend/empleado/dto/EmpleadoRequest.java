package com.pesguicom.backend.empleado.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmpleadoRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
        String nombre,

        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(max = 150)
        String apellidos,

        @NotBlank(message = "El documento es obligatorio")
        @Size(max = 20)
        String documento,

        @Email(message = "Email inválido")
        @Size(max = 150)
        String email,

        @Size(max = 30)
        String celular,

        @NotNull(message = "El puesto es obligatorio")
        Long puestoId,

        @NotNull(message = "El sueldo diario es obligatorio")
        @DecimalMin(value = "0.01", message = "El sueldo diario debe ser mayor que 0")
        @Digits(integer = 10, fraction = 2)
        BigDecimal sueldoDiario,

        @NotNull(message = "La fecha de ingreso es obligatoria")
        @PastOrPresent(message = "La fecha de ingreso no puede ser futura")
        LocalDate fechaIngreso,

        Boolean activo
) {
}
