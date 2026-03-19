package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.CompraRequest;
import com.example.gestion.dto.CompraResponse;
import com.example.gestion.service.CompraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping
    public List<CompraResponse> listarTodas() {
        return compraService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompraResponse> obtenerPorId(@PathVariable Integer id) {
        return compraService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/numero/{numeroCompra}")
    public ResponseEntity<CompraResponse> obtenerPorNumeroCompra(@PathVariable String numeroCompra) {
        return compraService.obtenerPorNumeroCompra(numeroCompra)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/proveedor/{idProveedor}")
    public List<CompraResponse> listarPorProveedor(@PathVariable Integer idProveedor) {
        return compraService.listarPorProveedor(idProveedor);
    }

    @GetMapping("/sucursal/{idSucursal}")
    public List<CompraResponse> listarPorSucursal(@PathVariable Integer idSucursal) {
        return compraService.listarPorSucursal(idSucursal);
    }

    @PostMapping
    public ResponseEntity<CompraResponse> crearCompra(@Valid @RequestBody CompraRequest request) {
        return ResponseEntity.ok(compraService.guardar(request));
    }
}