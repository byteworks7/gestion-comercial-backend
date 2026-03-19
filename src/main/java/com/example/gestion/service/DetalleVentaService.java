package com.example.gestion.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.DetalleVentaRequest;
import com.example.gestion.dto.DetalleVentaResponse;
import com.example.gestion.entity.DetalleVenta;
import com.example.gestion.entity.Inventario;
import com.example.gestion.repository.DetalleVentaRepository;
import com.example.gestion.repository.InventarioRepository;

@Service
public class DetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;
    private final InventarioRepository inventarioRepository;

    public DetalleVentaService(DetalleVentaRepository detalleVentaRepository,
                               InventarioRepository inventarioRepository) {
        this.detalleVentaRepository = detalleVentaRepository;
        this.inventarioRepository = inventarioRepository;
    }

    public List<DetalleVentaResponse> listarPorVenta(Integer idVenta) {
        return detalleVentaRepository.findByIdVenta(idVenta)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DetalleVentaResponse guardar(DetalleVentaRequest request) {

        Inventario inventario = inventarioRepository
                .findByIdSucursalAndIdProducto(request.getIdSucursal(), request.getIdProducto())
                .orElseThrow(() -> new RuntimeException("No existe inventario para el producto en la sucursal"));

        int stockDisponible = inventario.getStockActual() - inventario.getStockReservado();

        if (stockDisponible < request.getCantidad()) {
            throw new RuntimeException("Stock insuficiente para realizar la venta");
        }

        BigDecimal subtotal = request.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(request.getCantidad()));

        DetalleVenta detalle = new DetalleVenta();
        detalle.setIdVenta(request.getIdVenta());
        detalle.setIdProducto(request.getIdProducto());
        detalle.setCantidad(request.getCantidad());
        detalle.setPrecioUnitario(request.getPrecioUnitario());
        detalle.setSubtotal(subtotal);

        DetalleVenta guardado = detalleVentaRepository.save(detalle);

        inventario.setStockActual(inventario.getStockActual() - request.getCantidad());
        inventarioRepository.save(inventario);

        return toResponse(guardado);
    }

    private DetalleVentaResponse toResponse(DetalleVenta detalle) {
        DetalleVentaResponse response = new DetalleVentaResponse();
        response.setIdDetalleVenta(detalle.getIdDetalleVenta());
        response.setIdVenta(detalle.getIdVenta());
        response.setIdProducto(detalle.getIdProducto());
        response.setCantidad(detalle.getCantidad());
        response.setPrecioUnitario(detalle.getPrecioUnitario());
        response.setSubtotal(detalle.getSubtotal());
        return response;
    }
}