package com.pesguicom.backend.registrohoras;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RegistroHorasRepository extends JpaRepository<RegistroHoras, Long> {
    Optional<RegistroHoras> findByEmpleadoIdAndFecha(Long empleadoId, LocalDate fecha);
    boolean existsByEmpleadoIdAndFecha(Long empleadoId, LocalDate fecha);
    List<RegistroHoras> findByFechaBetween(LocalDate desde, LocalDate hasta);
    List<RegistroHoras> findByEmpleadoIdAndFechaBetween(Long empleadoId, LocalDate desde, LocalDate hasta);
}
