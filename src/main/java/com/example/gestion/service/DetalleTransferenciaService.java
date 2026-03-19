package com.example.gestion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.DetalleTransferenciaRequest;
import com.example.gestion.dto.DetalleTransferenciaResponse;
import com.example.gestion.entity.DetalleTransferencia;
import com.example.gestion.entity.Inventario;
import com.example.gestion.entity.Transferencia;
import com.example.gestion.repository.DetalleTransferenciaRepository;
import com.example.gestion.repository.InventarioRepository;
import com.example.gestion.repository.TransferenciaRepository;

@Service
public class DetalleTransferenciaService {

    private final DetalleTransferenciaRepository detalleRepo;
    private final InventarioRepository inventarioRepo;
    private final TransferenciaRepository transferenciaRepo;

    public DetalleTransferenciaService(
            DetalleTransferenciaRepository detalleRepo,
            InventarioRepository inventarioRepo,
            TransferenciaRepository transferenciaRepo) {

        this.detalleRepo = detalleRepo;
        this.inventarioRepo = inventarioRepo;
        this.transferenciaRepo = transferenciaRepo;
    }

    public List<DetalleTransferenciaResponse> listar(Integer idTransferencia) {

        return detalleRepo.findByIdTransferencia(idTransferencia)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DetalleTransferenciaResponse guardar(DetalleTransferenciaRequest request) {

        Transferencia transferencia = transferenciaRepo
                .findById(request.getIdTransferencia())
                .orElseThrow(() -> new RuntimeException("Transferencia no encontrada"));

        Integer origen = transferencia.getSucursalOrigenId();
        Integer destino = transferencia.getSucursalDestinoId();

        Inventario inventarioOrigen = inventarioRepo
                .findByIdSucursalAndIdProducto(origen, request.getIdProducto())
                .orElseThrow(() -> new RuntimeException("No hay stock en sucursal origen"));

        if (inventarioOrigen.getStockActual() < request.getCantidad()) {
            throw new RuntimeException("Stock insuficiente en sucursal origen");
        }

        inventarioOrigen.setStockActual(
                inventarioOrigen.getStockActual() - request.getCantidad());

        inventarioRepo.save(inventarioOrigen);

        Inventario inventarioDestino = inventarioRepo
                .findByIdSucursalAndIdProducto(destino, request.getIdProducto())
                .orElse(null);

        if (inventarioDestino == null) {

            inventarioDestino = new Inventario();
            inventarioDestino.setIdSucursal(destino);
            inventarioDestino.setIdProducto(request.getIdProducto());
            inventarioDestino.setStockActual(request.getCantidad());
            inventarioDestino.setStockReservado(0);

        } else {

            inventarioDestino.setStockActual(
                    inventarioDestino.getStockActual() + request.getCantidad());

        }

        inventarioRepo.save(inventarioDestino);

        DetalleTransferencia detalle = new DetalleTransferencia();
        detalle.setIdTransferencia(request.getIdTransferencia());
        detalle.setIdProducto(request.getIdProducto());
        detalle.setCantidad(request.getCantidad());

        return toResponse(detalleRepo.save(detalle));
    }

    private DetalleTransferenciaResponse toResponse(DetalleTransferencia d) {

        DetalleTransferenciaResponse r = new DetalleTransferenciaResponse();

        r.setIdDetalleTransferencia(d.getIdDetalleTransferencia());
        r.setIdTransferencia(d.getIdTransferencia());
        r.setIdProducto(d.getIdProducto());
        r.setCantidad(d.getCantidad());

        return r;
    }
}