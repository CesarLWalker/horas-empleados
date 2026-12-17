package com.pesguicom.backend.registrohoras;

import com.pesguicom.backend.registrohoras.dto.RegistroHorasRequest;
import com.pesguicom.backend.registrohoras.dto.RegistroHorasResponse;
import com.pesguicom.backend.registrohoras.dto.ResumenMensualResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/registros")
@RequiredArgsConstructor
public class RegistroHorasController {
    private final RegistroHorasService service;

    // Reporte por día: GET /api/v1/registros?fecha=2026-12-10
    @GetMapping
    public ResponseEntity<List<RegistroHorasResponse>> listarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate fecha
            ) {
        return ResponseEntity.ok(service.listarPorFecha(fecha));
    }

    // Reporte por empleado y rango: GET /api/v1/registros/empleado/1?desde=...&hasta=...
    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<RegistroHorasResponse>> listarPorEmpleado(
            @PathVariable Long empleadoId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
        return ResponseEntity.ok(service.listarPorEmpleadoYRango(empleadoId, desde, hasta));
    }

    // Resumen mensual: GET /api/v1/registros/resumen?empleadoId=1&year=2026&mes=12
    @GetMapping("/resumen")
    public ResponseEntity<ResumenMensualResponse> resumen(
            @RequestParam Long empleadoId,
            @RequestParam int year,
            @RequestParam int mes
    ) {
        return ResponseEntity.ok(service.resumenMensual(empleadoId, year, mes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroHorasResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtener(id));
    }

    @PostMapping
    public ResponseEntity<RegistroHorasResponse> crear(
            @Valid @RequestBody RegistroHorasRequest request) {
        RegistroHorasResponse creado = service.crear(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(creado.id()).toUri();
        return ResponseEntity.created(location).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistroHorasResponse> actualizar(
            @PathVariable Long id, @Valid @RequestBody RegistroHorasRequest request
    ) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
