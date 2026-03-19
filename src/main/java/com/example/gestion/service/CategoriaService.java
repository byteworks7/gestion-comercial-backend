package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.CategoriaRequest;
import com.example.gestion.dto.CategoriaResponse;
import com.example.gestion.entity.Categoria;
import com.example.gestion.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaResponse> listarTodas() {
        return categoriaRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<CategoriaResponse> obtenerPorId(Integer id) {
        return categoriaRepository.findById(id).map(this::toResponse);
    }

    public CategoriaResponse guardar(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNombre(request.getNombre());
        categoria.setDescripcion(request.getDescripcion());
        categoria.setEstado(request.getEstado());

        Categoria guardada = categoriaRepository.save(categoria);
        return toResponse(guardada);
    }

    public CategoriaResponse actualizar(Integer id, CategoriaRequest request) {
        Categoria existente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        existente.setNombre(request.getNombre());
        existente.setDescripcion(request.getDescripcion());
        existente.setEstado(request.getEstado());

        Categoria actualizada = categoriaRepository.save(existente);
        return toResponse(actualizada);
    }

    public CategoriaResponse eliminarLogico(Integer id) {
        Categoria existente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        existente.setEstado(false);

        Categoria eliminada = categoriaRepository.save(existente);
        return toResponse(eliminada);
    }

    private CategoriaResponse toResponse(Categoria categoria) {
        CategoriaResponse response = new CategoriaResponse();
        response.setIdCategoria(categoria.getIdCategoria());
        response.setNombre(categoria.getNombre());
        response.setDescripcion(categoria.getDescripcion());
        response.setEstado(categoria.getEstado());
        return response;
    }
}