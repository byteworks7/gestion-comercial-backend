package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.SucursalRequest;
import com.example.gestion.dto.SucursalResponse;
import com.example.gestion.service.SucursalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final SucursalService sucursalService;

    public SucursalController(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    @GetMapping
    public List<SucursalResponse> listarTodas() {
        return sucursalService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SucursalResponse> obtenerPorId(@PathVariable Integer id) {
        return sucursalService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SucursalResponse> crearSucursal(@Valid @RequestBody SucursalRequest request) {
        return ResponseEntity.ok(sucursalService.guardar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalResponse> actualizarSucursal(
            @PathVariable Integer id,
            @Valid @RequestBody SucursalRequest request) {

        return ResponseEntity.ok(sucursalService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SucursalResponse> eliminarSucursal(@PathVariable Integer id) {
        return ResponseEntity.ok(sucursalService.eliminarLogico(id));
    }
}