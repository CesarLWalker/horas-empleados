package com.pesguicom.backend.puesto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PuestoRepository extends JpaRepository<Puesto, Long> {
    Optional<Puesto> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
    List<Puesto> findByActivoTrue();
}
