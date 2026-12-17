package com.pesguicom.backend.registrohoras;

import com.pesguicom.backend.common.entity.BaseAuditableEntity;
import com.pesguicom.backend.empleado.Empleado;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "registros_horas", uniqueConstraints = @UniqueConstraint(
        name = "uq_registro_empleado_fecha", columnNames = {"empleado_id", "fecha"}
))
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class RegistroHoras extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empleado_id", nullable = false)
    private Empleado empleado;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "horas_normales", nullable = false, precision = 5, scale = 2)
    private BigDecimal horasNormales = BigDecimal.ZERO;

    @Column(name = "horas_extra", nullable = false, precision = 5, scale = 2)
    private BigDecimal horasExtra = BigDecimal.ZERO;

    @Column(length = 500)
    private String observaciones;

}
