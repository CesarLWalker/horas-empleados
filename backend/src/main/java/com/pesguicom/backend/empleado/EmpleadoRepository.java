package com.pesguicom.backend.empleado;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByDocumento(String documento);
    boolean existsByDocumento(String documento);
    boolean existsByEmail(String email);
    List<Empleado> findByActivoTrue();
    List<Empleado> findByPuestoId(Long puestoId);
}
