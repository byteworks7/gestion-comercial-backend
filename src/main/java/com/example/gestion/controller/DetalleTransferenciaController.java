package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.DetalleTransferenciaRequest;
import com.example.gestion.dto.DetalleTransferenciaResponse;
import com.example.gestion.service.DetalleTransferenciaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalle-transferencias")
public class DetalleTransferenciaController {

    private final DetalleTransferenciaService service;

    public DetalleTransferenciaController(DetalleTransferenciaService service) {
        this.service = service;
    }

    @GetMapping("/transferencia/{id}")
    public List<DetalleTransferenciaResponse> listar(@PathVariable Integer id) {
        return service.listar(id);
    }

    @PostMapping
    public ResponseEntity<DetalleTransferenciaResponse> crear(
            @Valid @RequestBody DetalleTransferenciaRequest request) {

        return ResponseEntity.ok(service.guardar(request));
    }
}