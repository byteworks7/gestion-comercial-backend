package com.example.gestion.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    List<Cliente> findByEstadoTrue();

    Optional<Cliente> findByNumeroDocumento(String numeroDocumento);

    List<Cliente> findByNombresContainingIgnoreCaseAndEstadoTrue(String nombres);
}