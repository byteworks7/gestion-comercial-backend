package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.DetalleVentaRequest;
import com.example.gestion.dto.DetalleVentaResponse;
import com.example.gestion.service.DetalleVentaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalle-ventas")
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;

    public DetalleVentaController(DetalleVentaService detalleVentaService) {
        this.detalleVentaService = detalleVentaService;
    }

    @GetMapping("/venta/{idVenta}")
    public List<DetalleVentaResponse> listarPorVenta(@PathVariable Integer idVenta) {
        return detalleVentaService.listarPorVenta(idVenta);
    }

    @PostMapping
    public ResponseEntity<DetalleVentaResponse> crearDetalleVenta(
            @Valid @RequestBody DetalleVentaRequest request) {
        return ResponseEntity.ok(detalleVentaService.guardar(request));
    }
}