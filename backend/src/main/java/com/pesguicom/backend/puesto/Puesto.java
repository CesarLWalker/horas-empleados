package com.pesguicom.backend.puesto;

import com.pesguicom.backend.common.entity.BaseAuditableEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "puestos")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Puesto extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(name = "sueldo_base_diario", precision = 12, scale = 2)
    private BigDecimal sueldoBaseDiario;

    @Column(nullable = false)
    private boolean activo = true;
}
