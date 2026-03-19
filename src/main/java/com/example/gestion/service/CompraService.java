package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.CompraRequest;
import com.example.gestion.dto.CompraResponse;
import com.example.gestion.entity.Compra;
import com.example.gestion.repository.CompraRepository;

@Service
public class CompraService {

    private final CompraRepository compraRepository;

    public CompraService(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    public List<CompraResponse> listarTodas() {
        return compraRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<CompraResponse> obtenerPorId(Integer id) {
        return compraRepository.findById(id).map(this::toResponse);
    }

    public Optional<CompraResponse> obtenerPorNumeroCompra(String numeroCompra) {
        return compraRepository.findByNumeroCompra(numeroCompra).map(this::toResponse);
    }

    public List<CompraResponse> listarPorProveedor(Integer idProveedor) {
        return compraRepository.findByIdProveedor(idProveedor)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<CompraResponse> listarPorSucursal(Integer idSucursal) {
        return compraRepository.findByIdSucursal(idSucursal)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CompraResponse guardar(CompraRequest request) {
        Compra compra = new Compra();
        compra.setNumeroCompra(request.getNumeroCompra());
        compra.setIdProveedor(request.getIdProveedor());
        compra.setIdSucursal(request.getIdSucursal());
        compra.setIdUsuario(request.getIdUsuario());
        compra.setSubtotal(request.getSubtotal());
        compra.setImpuesto(request.getImpuesto());
        compra.setTotal(request.getTotal());
        compra.setEstado(request.getEstado());
        compra.setObservacion(request.getObservacion());

        return toResponse(compraRepository.save(compra));
    }

    private CompraResponse toResponse(Compra compra) {
        CompraResponse response = new CompraResponse();
        response.setIdCompra(compra.getIdCompra());
        response.setNumeroCompra(compra.getNumeroCompra());
        response.setIdProveedor(compra.getIdProveedor());
        response.setIdSucursal(compra.getIdSucursal());
        response.setIdUsuario(compra.getIdUsuario());
        response.setFechaCompra(compra.getFechaCompra());
        response.setSubtotal(compra.getSubtotal());
        response.setImpuesto(compra.getImpuesto());
        response.setTotal(compra.getTotal());
        response.setEstado(compra.getEstado());
        response.setObservacion(compra.getObservacion());
        return response;
    }
}