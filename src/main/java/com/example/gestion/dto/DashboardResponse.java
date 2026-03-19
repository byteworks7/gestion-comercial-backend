package com.example.gestion.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private Long totalProductos;
    private Long totalClientes;
    private Long totalProveedores;
    private Long totalVentas;
    private BigDecimal montoTotalVentas;

    public Long getTotalProductos() {
        return totalProductos;
    }

    public void setTotalProductos(Long totalProductos) {
        this.totalProductos = totalProductos;
    }

    public Long getTotalClientes() {
        return totalClientes;
    }

    public void setTotalClientes(Long totalClientes) {
        this.totalClientes = totalClientes;
    }

    public Long getTotalProveedores() {
        return totalProveedores;
    }

    public void setTotalProveedores(Long totalProveedores) {
        this.totalProveedores = totalProveedores;
    }

    public Long getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(Long totalVentas) {
        this.totalVentas = totalVentas;
    }

    public BigDecimal getMontoTotalVentas() {
        return montoTotalVentas;
    }

    public void setMontoTotalVentas(BigDecimal montoTotalVentas) {
        this.montoTotalVentas = montoTotalVentas;
    }
}