package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.ProductoRequest;
import com.example.gestion.dto.ProductoResponse;
import com.example.gestion.entity.Producto;
import com.example.gestion.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoResponse> listarTodos() {
        return productoRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<ProductoResponse> obtenerPorId(Integer id) {
        return productoRepository.findById(id).map(this::toResponse);
    }

    public Optional<ProductoResponse> obtenerPorCodigo(String codigo) {
        return productoRepository.findByCodigo(codigo).map(this::toResponse);
    }

    public ProductoResponse guardar(ProductoRequest request) {
        Producto producto = new Producto();
        producto.setCodigo(request.getCodigo());
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setIdCategoria(request.getIdCategoria());
        producto.setIdMarca(request.getIdMarca());
        producto.setPrecioCompra(request.getPrecioCompra());
        producto.setPrecioVenta(request.getPrecioVenta());
        producto.setStockMinimo(request.getStockMinimo());
        producto.setEstado(request.getEstado());

        Producto guardado = productoRepository.save(producto);
        return toResponse(guardado);
    }

    public ProductoResponse actualizar(Integer id, ProductoRequest request) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        existente.setCodigo(request.getCodigo());
        existente.setNombre(request.getNombre());
        existente.setDescripcion(request.getDescripcion());
        existente.setIdCategoria(request.getIdCategoria());
        existente.setIdMarca(request.getIdMarca());
        existente.setPrecioCompra(request.getPrecioCompra());
        existente.setPrecioVenta(request.getPrecioVenta());
        existente.setStockMinimo(request.getStockMinimo());
        existente.setEstado(request.getEstado());

        Producto actualizado = productoRepository.save(existente);
        return toResponse(actualizado);
    }

    public ProductoResponse eliminarLogico(Integer id) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        existente.setEstado(false);

        Producto eliminado = productoRepository.save(existente);
        return toResponse(eliminado);
    }

    private ProductoResponse toResponse(Producto producto) {
        ProductoResponse response = new ProductoResponse();
        response.setIdProducto(producto.getIdProducto());
        response.setCodigo(producto.getCodigo());
        response.setNombre(producto.getNombre());
        response.setDescripcion(producto.getDescripcion());
        response.setIdCategoria(producto.getIdCategoria());
        response.setIdMarca(producto.getIdMarca());
        response.setPrecioCompra(producto.getPrecioCompra());
        response.setPrecioVenta(producto.getPrecioVenta());
        response.setStockMinimo(producto.getStockMinimo());
        response.setImagenUrl(producto.getImagenUrl());
        response.setEstado(producto.getEstado());
        response.setFechaCreacion(producto.getFechaCreacion());
        response.setFechaModificacion(producto.getFechaModificacion());
        return response;
    }
}