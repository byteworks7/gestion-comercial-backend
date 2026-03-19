package com.example.gestion.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Transferencia;

public interface TransferenciaRepository extends JpaRepository<Transferencia, Integer> {

    Optional<Transferencia> findByNumeroTransferencia(String numeroTransferencia);

    List<Transferencia> findBySucursalOrigenId(Integer sucursalOrigenId);

    List<Transferencia> findBySucursalDestinoId(Integer sucursalDestinoId);
}