package com.example.gestion.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.gestion.entity.Venta;

public interface VentaRepository extends JpaRepository<Venta, Integer> {

    Optional<Venta> findByNumeroVenta(String numeroVenta);

    List<Venta> findByIdCliente(Integer idCliente);

    List<Venta> findByIdSucursal(Integer idSucursal);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v")
    BigDecimal sumarTotalVentas();
}