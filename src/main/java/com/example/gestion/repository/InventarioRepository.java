package com.example.gestion.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion.entity.Inventario;

public interface InventarioRepository extends JpaRepository<Inventario, Integer> {

    List<Inventario> findByIdSucursal(Integer idSucursal);

    List<Inventario> findByIdProducto(Integer idProducto);

    Optional<Inventario> findByIdSucursalAndIdProducto(Integer idSucursal, Integer idProducto);
}