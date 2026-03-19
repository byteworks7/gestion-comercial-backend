package com.example.gestion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.DetalleTransferencia;

public interface DetalleTransferenciaRepository extends JpaRepository<DetalleTransferencia, Integer> {

    List<DetalleTransferencia> findByIdTransferencia(Integer idTransferencia);

}