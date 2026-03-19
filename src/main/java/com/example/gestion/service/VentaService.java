package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.VentaRequest;
import com.example.gestion.dto.VentaResponse;
import com.example.gestion.entity.Venta;
import com.example.gestion.repository.VentaRepository;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public List<VentaResponse> listarTodas() {
        return ventaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<VentaResponse> obtenerPorId(Integer id) {
        return ventaRepository.findById(id).map(this::toResponse);
    }

    public Optional<VentaResponse> obtenerPorNumeroVenta(String numeroVenta) {
        return ventaRepository.findByNumeroVenta(numeroVenta).map(this::toResponse);
    }

    public List<VentaResponse> listarPorCliente(Integer idCliente) {
        return ventaRepository.findByIdCliente(idCliente)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<VentaResponse> listarPorSucursal(Integer idSucursal) {
        return ventaRepository.findByIdSucursal(idSucursal)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public VentaResponse guardar(VentaRequest request) {
        Venta venta = new Venta();
        venta.setNumeroVenta(request.getNumeroVenta());
        venta.setIdCliente(request.getIdCliente());
        venta.setIdSucursal(request.getIdSucursal());
        venta.setIdUsuario(request.getIdUsuario());
        venta.setTipoComprobante(request.getTipoComprobante());
        venta.setSubtotal(request.getSubtotal());
        venta.setImpuesto(request.getImpuesto());
        venta.setTotal(request.getTotal());
        venta.setEstado(request.getEstado());

        return toResponse(ventaRepository.save(venta));
    }

    private VentaResponse toResponse(Venta venta) {
        VentaResponse response = new VentaResponse();
        response.setIdVenta(venta.getIdVenta());
        response.setNumeroVenta(venta.getNumeroVenta());
        response.setIdCliente(venta.getIdCliente());
        response.setIdSucursal(venta.getIdSucursal());
        response.setIdUsuario(venta.getIdUsuario());
        response.setFechaVenta(venta.getFechaVenta());
        response.setTipoComprobante(venta.getTipoComprobante());
        response.setSubtotal(venta.getSubtotal());
        response.setImpuesto(venta.getImpuesto());
        response.setTotal(venta.getTotal());
        response.setEstado(venta.getEstado());
        return response;
    }
}