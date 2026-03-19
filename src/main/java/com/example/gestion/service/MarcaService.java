package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.MarcaRequest;
import com.example.gestion.dto.MarcaResponse;
import com.example.gestion.entity.Marca;
import com.example.gestion.repository.MarcaRepository;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<MarcaResponse> listarTodas() {
        return marcaRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<MarcaResponse> obtenerPorId(Integer id) {
        return marcaRepository.findById(id).map(this::toResponse);
    }

    public MarcaResponse guardar(MarcaRequest request) {

        Marca marca = new Marca();
        marca.setNombre(request.getNombre());
        marca.setDescripcion(request.getDescripcion());
        marca.setEstado(request.getEstado());

        Marca guardada = marcaRepository.save(marca);

        return toResponse(guardada);
    }

    public MarcaResponse actualizar(Integer id, MarcaRequest request) {

        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        marca.setNombre(request.getNombre());
        marca.setDescripcion(request.getDescripcion());
        marca.setEstado(request.getEstado());

        return toResponse(marcaRepository.save(marca));
    }

    public MarcaResponse eliminarLogico(Integer id) {

        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        marca.setEstado(false);

        return toResponse(marcaRepository.save(marca));
    }

    private MarcaResponse toResponse(Marca marca) {

        MarcaResponse response = new MarcaResponse();

        response.setIdMarca(marca.getIdMarca());
        response.setNombre(marca.getNombre());
        response.setDescripcion(marca.getDescripcion());
        response.setEstado(marca.getEstado());

        return response;
    }
}