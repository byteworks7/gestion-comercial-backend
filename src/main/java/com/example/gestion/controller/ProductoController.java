package com.example.gestion.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.gestion.dto.ProductoRequest;
import com.example.gestion.dto.ProductoResponse;
import com.example.gestion.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Gestión de productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Operation(summary = "Listar productos", description = "Devuelve todos los productos registrados")
    @GetMapping
    public List<ProductoResponse> listarTodos() {
        return productoService.listarTodos();
    }

    @Operation(summary = "Buscar producto por ID", description = "Devuelve un producto según su identificador")
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerPorId(@PathVariable Integer id) {
        return productoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Buscar producto por código", description = "Devuelve un producto según su código")
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<ProductoResponse> obtenerPorCodigo(@PathVariable String codigo) {
        return productoService.obtenerPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear producto", description = "Registra un nuevo producto")
    @PostMapping
    public ResponseEntity<ProductoResponse> crearProducto(@Valid @RequestBody ProductoRequest request) {
        ProductoResponse nuevoProducto = productoService.guardar(request);
        return ResponseEntity.ok(nuevoProducto);
    }

    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente")
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizarProducto(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoRequest request) {

        ProductoResponse actualizado = productoService.actualizar(id, request);
        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Eliminar producto", description = "Realiza la eliminación lógica de un producto")
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductoResponse> eliminarProducto(@PathVariable Integer id) {
        ProductoResponse eliminado = productoService.eliminarLogico(id);
        return ResponseEntity.ok(eliminado);
    }
}