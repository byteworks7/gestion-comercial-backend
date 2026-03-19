package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.MarcaRequest;
import com.example.gestion.dto.MarcaResponse;
import com.example.gestion.service.MarcaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public List<MarcaResponse> listarTodas() {
        return marcaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaResponse> obtenerPorId(@PathVariable Integer id) {
        return marcaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MarcaResponse> crearMarca(@Valid @RequestBody MarcaRequest request) {

        MarcaResponse nueva = marcaService.guardar(request);

        return ResponseEntity.ok(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaResponse> actualizarMarca(
            @PathVariable Integer id,
            @Valid @RequestBody MarcaRequest request) {

        MarcaResponse actualizada = marcaService.actualizar(id, request);

        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MarcaResponse> eliminarMarca(@PathVariable Integer id) {

        MarcaResponse eliminada = marcaService.eliminarLogico(id);

        return ResponseEntity.ok(eliminada);
    }
}