package com.pesguicom.backend.empleado;

import com.pesguicom.backend.common.entity.BaseAuditableEntity;
import com.pesguicom.backend.puesto.Puesto;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empleados")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Empleado extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 150)
    private String apellidos;

    @Column(nullable = false, unique = true, length = 20)
    private String documento;

    @Column(unique = true, length = 150)
    private String email;

    @Column(length = 30)
    private String celular;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "puesto_id", nullable = false)
    private Puesto puesto;

    @Column(name = "sueldo_diario", nullable = false, precision = 12, scale = 2)
    private BigDecimal sueldoDiario;

    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;

    @Column(nullable = false)
    private boolean activo = true;
}
