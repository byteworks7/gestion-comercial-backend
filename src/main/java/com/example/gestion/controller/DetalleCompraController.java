package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.DetalleCompraRequest;
import com.example.gestion.dto.DetalleCompraResponse;
import com.example.gestion.service.DetalleCompraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/detalle-compras")
public class DetalleCompraController {

    private final DetalleCompraService detalleCompraService;

    public DetalleCompraController(DetalleCompraService detalleCompraService) {
        this.detalleCompraService = detalleCompraService;
    }

    @GetMapping("/compra/{idCompra}")
    public List<DetalleCompraResponse> listarPorCompra(@PathVariable Integer idCompra) {
        return detalleCompraService.listarPorCompra(idCompra);
    }

    @PostMapping
    public ResponseEntity<DetalleCompraResponse> crearDetalleCompra(
            @Valid @RequestBody DetalleCompraRequest request) {
        return ResponseEntity.ok(detalleCompraService.guardar(request));
    }
}