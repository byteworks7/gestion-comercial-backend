package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.VentaRequest;
import com.example.gestion.dto.VentaResponse;
import com.example.gestion.service.VentaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public List<VentaResponse> listarTodas() {
        return ventaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaResponse> obtenerPorId(@PathVariable Integer id) {
        return ventaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/numero/{numeroVenta}")
    public ResponseEntity<VentaResponse> obtenerPorNumeroVenta(@PathVariable String numeroVenta) {
        return ventaService.obtenerPorNumeroVenta(numeroVenta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public List<VentaResponse> listarPorCliente(@PathVariable Integer idCliente) {
        return ventaService.listarPorCliente(idCliente);
    }

    @GetMapping("/sucursal/{idSucursal}")
    public List<VentaResponse> listarPorSucursal(@PathVariable Integer idSucursal) {
        return ventaService.listarPorSucursal(idSucursal);
    }

    @PostMapping
    public ResponseEntity<VentaResponse> crearVenta(@Valid @RequestBody VentaRequest request) {
        return ResponseEntity.ok(ventaService.guardar(request));
    }
}