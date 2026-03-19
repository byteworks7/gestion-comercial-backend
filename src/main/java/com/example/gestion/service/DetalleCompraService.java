package com.example.gestion.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.DetalleCompraRequest;
import com.example.gestion.dto.DetalleCompraResponse;
import com.example.gestion.entity.DetalleCompra;
import com.example.gestion.entity.Inventario;
import com.example.gestion.repository.DetalleCompraRepository;
import com.example.gestion.repository.InventarioRepository;

@Service
public class DetalleCompraService {

    private final DetalleCompraRepository detalleCompraRepository;
    private final InventarioRepository inventarioRepository;

    public DetalleCompraService(DetalleCompraRepository detalleCompraRepository,
                                InventarioRepository inventarioRepository) {
        this.detalleCompraRepository = detalleCompraRepository;
        this.inventarioRepository = inventarioRepository;
    }

    public List<DetalleCompraResponse> listarPorCompra(Integer idCompra) {
        return detalleCompraRepository.findByIdCompra(idCompra)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DetalleCompraResponse guardar(DetalleCompraRequest request) {

        BigDecimal subtotal = request.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(request.getCantidad()));

        DetalleCompra detalle = new DetalleCompra();
        detalle.setIdCompra(request.getIdCompra());
        detalle.setIdProducto(request.getIdProducto());
        detalle.setCantidad(request.getCantidad());
        detalle.setPrecioUnitario(request.getPrecioUnitario());
        detalle.setSubtotal(subtotal);

        DetalleCompra guardado = detalleCompraRepository.save(detalle);

        Inventario inventario = inventarioRepository
                .findByIdSucursalAndIdProducto(request.getIdSucursal(), request.getIdProducto())
                .orElseGet(() -> {
                    Inventario nuevo = new Inventario();
                    nuevo.setIdSucursal(request.getIdSucursal());
                    nuevo.setIdProducto(request.getIdProducto());
                    nuevo.setStockActual(0);
                    nuevo.setStockReservado(0);
                    return nuevo;
                });

        inventario.setStockActual(inventario.getStockActual() + request.getCantidad());
        inventarioRepository.save(inventario);

        return toResponse(guardado);
    }

    private DetalleCompraResponse toResponse(DetalleCompra detalle) {
        DetalleCompraResponse response = new DetalleCompraResponse();
        response.setIdDetalleCompra(detalle.getIdDetalleCompra());
        response.setIdCompra(detalle.getIdCompra());
        response.setIdProducto(detalle.getIdProducto());
        response.setCantidad(detalle.getCantidad());
        response.setPrecioUnitario(detalle.getPrecioUnitario());
        response.setSubtotal(detalle.getSubtotal());
        return response;
    }
}