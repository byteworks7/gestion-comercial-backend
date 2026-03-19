package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.SucursalRequest;
import com.example.gestion.dto.SucursalResponse;
import com.example.gestion.entity.Sucursal;
import com.example.gestion.repository.SucursalRepository;

@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    public List<SucursalResponse> listarTodas() {
        return sucursalRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<SucursalResponse> obtenerPorId(Integer id) {
        return sucursalRepository.findById(id).map(this::toResponse);
    }

    public SucursalResponse guardar(SucursalRequest request) {
        Sucursal sucursal = new Sucursal();
        sucursal.setNombre(request.getNombre());
        sucursal.setDireccion(request.getDireccion());
        sucursal.setTelefono(request.getTelefono());
        sucursal.setCorreo(request.getCorreo());
        sucursal.setEstado(request.getEstado());

        return toResponse(sucursalRepository.save(sucursal));
    }

    public SucursalResponse actualizar(Integer id, SucursalRequest request) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        sucursal.setNombre(request.getNombre());
        sucursal.setDireccion(request.getDireccion());
        sucursal.setTelefono(request.getTelefono());
        sucursal.setCorreo(request.getCorreo());
        sucursal.setEstado(request.getEstado());

        return toResponse(sucursalRepository.save(sucursal));
    }

    public SucursalResponse eliminarLogico(Integer id) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        sucursal.setEstado(false);

        return toResponse(sucursalRepository.save(sucursal));
    }

    private SucursalResponse toResponse(Sucursal sucursal) {
        SucursalResponse response = new SucursalResponse();
        response.setIdSucursal(sucursal.getIdSucursal());
        response.setNombre(sucursal.getNombre());
        response.setDireccion(sucursal.getDireccion());
        response.setTelefono(sucursal.getTelefono());
        response.setCorreo(sucursal.getCorreo());
        response.setEstado(sucursal.getEstado());
        return response;
    }
}