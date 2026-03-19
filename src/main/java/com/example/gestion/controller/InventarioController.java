package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.InventarioRequest;
import com.example.gestion.dto.InventarioResponse;
import com.example.gestion.service.InventarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @GetMapping
    public List<InventarioResponse> listarTodos() {
        return inventarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventarioResponse> obtenerPorId(@PathVariable Integer id) {
        return inventarioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/sucursal/{idSucursal}")
    public List<InventarioResponse> listarPorSucursal(@PathVariable Integer idSucursal) {
        return inventarioService.listarPorSucursal(idSucursal);
    }

    @GetMapping("/producto/{idProducto}")
    public List<InventarioResponse> listarPorProducto(@PathVariable Integer idProducto) {
        return inventarioService.listarPorProducto(idProducto);
    }

    @GetMapping("/buscar")
    public ResponseEntity<InventarioResponse> obtenerPorSucursalYProducto(
            @RequestParam Integer idSucursal,
            @RequestParam Integer idProducto) {

        return inventarioService.obtenerPorSucursalYProducto(idSucursal, idProducto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<InventarioResponse> crearInventario(@Valid @RequestBody InventarioRequest request) {
        return ResponseEntity.ok(inventarioService.guardar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventarioResponse> actualizarInventario(
            @PathVariable Integer id,
            @Valid @RequestBody InventarioRequest request) {

        return ResponseEntity.ok(inventarioService.actualizar(id, request));
    }
}