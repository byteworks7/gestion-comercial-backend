package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.TransferenciaRequest;
import com.example.gestion.dto.TransferenciaResponse;
import com.example.gestion.entity.Transferencia;
import com.example.gestion.repository.TransferenciaRepository;

@Service
public class TransferenciaService {

    private final TransferenciaRepository transferenciaRepository;

    public TransferenciaService(TransferenciaRepository transferenciaRepository) {
        this.transferenciaRepository = transferenciaRepository;
    }

    public List<TransferenciaResponse> listarTodas() {
        return transferenciaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<TransferenciaResponse> obtenerPorId(Integer id) {
        return transferenciaRepository.findById(id).map(this::toResponse);
    }

    public Optional<TransferenciaResponse> obtenerPorNumero(String numeroTransferencia) {
        return transferenciaRepository.findByNumeroTransferencia(numeroTransferencia)
                .map(this::toResponse);
    }

    public List<TransferenciaResponse> listarPorOrigen(Integer sucursalOrigenId) {
        return transferenciaRepository.findBySucursalOrigenId(sucursalOrigenId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<TransferenciaResponse> listarPorDestino(Integer sucursalDestinoId) {
        return transferenciaRepository.findBySucursalDestinoId(sucursalDestinoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TransferenciaResponse guardar(TransferenciaRequest request) {
        if (request.getSucursalOrigenId().equals(request.getSucursalDestinoId())) {
            throw new RuntimeException("La sucursal origen y destino no pueden ser iguales");
        }

        Transferencia transferencia = new Transferencia();
        transferencia.setNumeroTransferencia(request.getNumeroTransferencia());
        transferencia.setSucursalOrigenId(request.getSucursalOrigenId());
        transferencia.setSucursalDestinoId(request.getSucursalDestinoId());
        transferencia.setIdUsuario(request.getIdUsuario());
        transferencia.setEstado(request.getEstado());
        transferencia.setObservacion(request.getObservacion());

        return toResponse(transferenciaRepository.save(transferencia));
    }

    private TransferenciaResponse toResponse(Transferencia transferencia) {
        TransferenciaResponse response = new TransferenciaResponse();
        response.setIdTransferencia(transferencia.getIdTransferencia());
        response.setNumeroTransferencia(transferencia.getNumeroTransferencia());
        response.setSucursalOrigenId(transferencia.getSucursalOrigenId());
        response.setSucursalDestinoId(transferencia.getSucursalDestinoId());
        response.setIdUsuario(transferencia.getIdUsuario());
        response.setFechaTransferencia(transferencia.getFechaTransferencia());
        response.setEstado(transferencia.getEstado());
        response.setObservacion(transferencia.getObservacion());
        return response;
    }
}