package com.pesguicom.backend;

import com.pesguicom.backend.registrohoras.SueldoCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class SueldoCalculatorTest {

    private final SueldoCalculator calculator = new SueldoCalculator(8, new BigDecimal("1.5"));

    @Test
    void jornada_completa_sin_extra_paga_sueldo_completo() {
        BigDecimal sueldo = calculator.sueldoDelDia(
                new BigDecimal("80000.00"),
                new BigDecimal("8.00"),
                BigDecimal.ZERO
        );
        assertThat(sueldo).isEqualByComparingTo("80000.00");
    }

    @Test
    void media_jornada_paga_mitad() {
        BigDecimal sueldo = calculator.sueldoDelDia(
                new BigDecimal("800000.00"),
                new BigDecimal("4.00"),
                BigDecimal.ZERO
        );
        assertThat(sueldo).isEqualByComparingTo("40000.00");
    }

    @Test
    void dos_horas_extra_aplican_recargo() {
        // tarifa = 10000; 8h normales = 80000; 2h extra = 2 * 10000 * 1.5 = 30000
        BigDecimal sueldo = calculator.sueldoDelDia(
                new BigDecimal("80000.00"),
                new BigDecimal("8.00"),
                new BigDecimal("2.00")
        );
        assertThat(sueldo).isEqualByComparingTo("110000.00");
    }

}
