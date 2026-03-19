package com.example.gestion.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Compra;

public interface CompraRepository extends JpaRepository<Compra, Integer> {

    Optional<Compra> findByNumeroCompra(String numeroCompra);

    List<Compra> findByIdProveedor(Integer idProveedor);

    List<Compra> findByIdSucursal(Integer idSucursal);
}