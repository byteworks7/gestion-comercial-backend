package com.example.gestion.dto;

import java.math.BigDecimal;

public class ProductoMasVendidoResponse {

    private Integer idProducto;
    private Integer cantidadVendida;
    private BigDecimal montoVendido;

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public Integer getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(Integer cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    public BigDecimal getMontoVendido() {
        return montoVendido;
    }

    public void setMontoVendido(BigDecimal montoVendido) {
        this.montoVendido = montoVendido;
    }
}