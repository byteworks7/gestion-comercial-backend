package com.example.gestion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.gestion.dto.ClienteRequest;
import com.example.gestion.dto.ClienteResponse;
import com.example.gestion.entity.Cliente;
import com.example.gestion.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteResponse> listarTodos() {
        return clienteRepository.findByEstadoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<ClienteResponse> obtenerPorId(Integer id) {
        return clienteRepository.findById(id).map(this::toResponse);
    }

    public Optional<ClienteResponse> obtenerPorNumeroDocumento(String numeroDocumento) {
        return clienteRepository.findByNumeroDocumento(numeroDocumento).map(this::toResponse);
    }

    public List<ClienteResponse> buscarPorNombre(String nombres) {
        return clienteRepository.findByNombresContainingIgnoreCaseAndEstadoTrue(nombres)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ClienteResponse guardar(ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setTipoDocumento(request.getTipoDocumento());
        cliente.setNumeroDocumento(request.getNumeroDocumento());
        cliente.setNombres(request.getNombres());
        cliente.setApellidos(request.getApellidos());
        cliente.setTelefono(request.getTelefono());
        cliente.setCorreo(request.getCorreo());
        cliente.setDireccion(request.getDireccion());
        cliente.setEstado(request.getEstado());

        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse actualizar(Integer id, ClienteRequest request) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setTipoDocumento(request.getTipoDocumento());
        cliente.setNumeroDocumento(request.getNumeroDocumento());
        cliente.setNombres(request.getNombres());
        cliente.setApellidos(request.getApellidos());
        cliente.setTelefono(request.getTelefono());
        cliente.setCorreo(request.getCorreo());
        cliente.setDireccion(request.getDireccion());
        cliente.setEstado(request.getEstado());

        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse eliminarLogico(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setEstado(false);

        return toResponse(clienteRepository.save(cliente));
    }

    private ClienteResponse toResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();
        response.setIdCliente(cliente.getIdCliente());
        response.setTipoDocumento(cliente.getTipoDocumento());
        response.setNumeroDocumento(cliente.getNumeroDocumento());
        response.setNombres(cliente.getNombres());
        response.setApellidos(cliente.getApellidos());
        response.setTelefono(cliente.getTelefono());
        response.setCorreo(cliente.getCorreo());
        response.setDireccion(cliente.getDireccion());
        response.setEstado(cliente.getEstado());
        return response;
    }
}