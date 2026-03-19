package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.InventarioRequest;
import com.example.gestion.dto.InventarioResponse;
import com.example.gestion.entity.Inventario;
import com.example.gestion.repository.InventarioRepository;

@Service
public class InventarioService {

    private final InventarioRepository inventarioRepository;

    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    public List<InventarioResponse> listarTodos() {
        return inventarioRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<InventarioResponse> obtenerPorId(Integer id) {
        return inventarioRepository.findById(id).map(this::toResponse);
    }

    public List<InventarioResponse> listarPorSucursal(Integer idSucursal) {
        return inventarioRepository.findByIdSucursal(idSucursal)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<InventarioResponse> listarPorProducto(Integer idProducto) {
        return inventarioRepository.findByIdProducto(idProducto)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<InventarioResponse> obtenerPorSucursalYProducto(Integer idSucursal, Integer idProducto) {
        return inventarioRepository.findByIdSucursalAndIdProducto(idSucursal, idProducto)
                .map(this::toResponse);
    }

    public InventarioResponse guardar(InventarioRequest request) {
        Inventario inventario = new Inventario();
        inventario.setIdSucursal(request.getIdSucursal());
        inventario.setIdProducto(request.getIdProducto());
        inventario.setStockActual(request.getStockActual());
        inventario.setStockReservado(request.getStockReservado());

        return toResponse(inventarioRepository.save(inventario));
    }

    public InventarioResponse actualizar(Integer id, InventarioRequest request) {
        Inventario inventario = inventarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));

        inventario.setIdSucursal(request.getIdSucursal());
        inventario.setIdProducto(request.getIdProducto());
        inventario.setStockActual(request.getStockActual());
        inventario.setStockReservado(request.getStockReservado());

        return toResponse(inventarioRepository.save(inventario));
    }

    private InventarioResponse toResponse(Inventario inventario) {
        InventarioResponse response = new InventarioResponse();
        response.setIdInventario(inventario.getIdInventario());
        response.setIdSucursal(inventario.getIdSucursal());
        response.setIdProducto(inventario.getIdProducto());
        response.setStockActual(inventario.getStockActual());
        response.setStockReservado(inventario.getStockReservado());
        response.setStockDisponible(inventario.getStockActual() - inventario.getStockReservado());
        return response;
    }
}