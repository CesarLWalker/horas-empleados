package com.pesguicom.backend.registrohoras;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@Component
public class SueldoCalculator {
    private final int jornadaDiariaHoras;
    private final BigDecimal recargarHoraExtra;

    public SueldoCalculator(
            @Value("${app.nomina.jornada-diaria-horas:8}") int jornadaDiariaHoras,
            @Value("${app.nomina.recargo-hora-extra:1.5}") BigDecimal recargarHoraExtra
    ) {
        this.jornadaDiariaHoras = jornadaDiariaHoras;
        this.recargarHoraExtra = recargarHoraExtra;
    }

    public BigDecimal tarifaHora(BigDecimal sueldoDiario) {
        Objects.requireNonNull(sueldoDiario, "Sueldo Diario no puede ser nul");
        return sueldoDiario.divide(BigDecimal.valueOf(jornadaDiariaHoras),
                4, RoundingMode.HALF_UP);
    }

    /*
     * Sueldo del día = horas normales * tarifa + horas extra * tarifa * recargo.
     * Redondeo a 2 decimales (moneda).
     */
    public BigDecimal sueldoDelDia(BigDecimal sueldoDiario,
                                   BigDecimal horasNormales,
                                   BigDecimal horasExtra) {
        BigDecimal tarifa = tarifaHora(sueldoDiario);
        BigDecimal pagoNormal = horasNormales.multiply(tarifa);
        BigDecimal pagoExtra = horasExtra.multiply(tarifa).multiply(recargarHoraExtra);

        return pagoNormal.add(pagoExtra).setScale(2, RoundingMode.HALF_UP);
    }

    public int getJornadaDiariaHoras() {
        return jornadaDiariaHoras;
    }

    public BigDecimal getRecargarHoraExtra() {
        return recargarHoraExtra;
    }
}
