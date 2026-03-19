package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.TransferenciaRequest;
import com.example.gestion.dto.TransferenciaResponse;
import com.example.gestion.service.TransferenciaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    public TransferenciaController(TransferenciaService transferenciaService) {
        this.transferenciaService = transferenciaService;
    }

    @GetMapping
    public List<TransferenciaResponse> listarTodas() {
        return transferenciaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferenciaResponse> obtenerPorId(@PathVariable Integer id) {
        return transferenciaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/numero/{numeroTransferencia}")
    public ResponseEntity<TransferenciaResponse> obtenerPorNumero(@PathVariable String numeroTransferencia) {
        return transferenciaService.obtenerPorNumero(numeroTransferencia)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/origen/{sucursalOrigenId}")
    public List<TransferenciaResponse> listarPorOrigen(@PathVariable Integer sucursalOrigenId) {
        return transferenciaService.listarPorOrigen(sucursalOrigenId);
    }

    @GetMapping("/destino/{sucursalDestinoId}")
    public List<TransferenciaResponse> listarPorDestino(@PathVariable Integer sucursalDestinoId) {
        return transferenciaService.listarPorDestino(sucursalDestinoId);
    }

    @PostMapping
    public ResponseEntity<TransferenciaResponse> crearTransferencia(
            @Valid @RequestBody TransferenciaRequest request) {
        return ResponseEntity.ok(transferenciaService.guardar(request));
    }
}