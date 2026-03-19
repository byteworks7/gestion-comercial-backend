package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.ProveedorRequest;
import com.example.gestion.dto.ProveedorResponse;
import com.example.gestion.entity.Proveedor;
import com.example.gestion.repository.ProveedorRepository;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public List<ProveedorResponse> listarTodos() {
        return proveedorRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<ProveedorResponse> obtenerPorId(Integer id) {
        return proveedorRepository.findById(id).map(this::toResponse);
    }

    public Optional<ProveedorResponse> obtenerPorRuc(String ruc) {
        return proveedorRepository.findByRuc(ruc).map(this::toResponse);
    }

    public ProveedorResponse guardar(ProveedorRequest request) {
        Proveedor proveedor = new Proveedor();
        proveedor.setRuc(request.getRuc());
        proveedor.setRazonSocial(request.getRazonSocial());
        proveedor.setContacto(request.getContacto());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setCorreo(request.getCorreo());
        proveedor.setDireccion(request.getDireccion());
        proveedor.setEstado(request.getEstado());

        return toResponse(proveedorRepository.save(proveedor));
    }

    public ProveedorResponse actualizar(Integer id, ProveedorRequest request) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        proveedor.setRuc(request.getRuc());
        proveedor.setRazonSocial(request.getRazonSocial());
        proveedor.setContacto(request.getContacto());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setCorreo(request.getCorreo());
        proveedor.setDireccion(request.getDireccion());
        proveedor.setEstado(request.getEstado());

        return toResponse(proveedorRepository.save(proveedor));
    }

    public ProveedorResponse eliminarLogico(Integer id) {
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        proveedor.setEstado(false);

        return toResponse(proveedorRepository.save(proveedor));
    }

    private ProveedorResponse toResponse(Proveedor proveedor) {
        ProveedorResponse response = new ProveedorResponse();
        response.setIdProveedor(proveedor.getIdProveedor());
        response.setRuc(proveedor.getRuc());
        response.setRazonSocial(proveedor.getRazonSocial());
        response.setContacto(proveedor.getContacto());
        response.setTelefono(proveedor.getTelefono());
        response.setCorreo(proveedor.getCorreo());
        response.setDireccion(proveedor.getDireccion());
        response.setEstado(proveedor.getEstado());
        return response;
    }
}