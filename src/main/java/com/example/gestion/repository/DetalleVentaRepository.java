package com.example.gestion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.gestion.entity.DetalleVenta;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {

    List<DetalleVenta> findByIdVenta(Integer idVenta);

    @Query("""
        SELECT dv.idProducto, SUM(dv.cantidad), SUM(dv.subtotal)
        FROM DetalleVenta dv
        GROUP BY dv.idProducto
        ORDER BY SUM(dv.cantidad) DESC
    """)
    List<Object[]> obtenerProductosMasVendidos();
}