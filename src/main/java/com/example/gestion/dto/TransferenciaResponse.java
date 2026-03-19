package com.example.gestion.dto;

import java.time.LocalDateTime;

public class TransferenciaResponse {

    private Integer idTransferencia;
    private String numeroTransferencia;
    private Integer sucursalOrigenId;
    private Integer sucursalDestinoId;
    private Integer idUsuario;
    private LocalDateTime fechaTransferencia;
    private String estado;
    private String observacion;

    public TransferenciaResponse() {
    }

    public Integer getIdTransferencia() {
        return idTransferencia;
    }

    public void setIdTransferencia(Integer idTransferencia) {
        this.idTransferencia = idTransferencia;
    }

    public String getNumeroTransferencia() {
        return numeroTransferencia;
    }

    public void setNumeroTransferencia(String numeroTransferencia) {
        this.numeroTransferencia = numeroTransferencia;
    }

    public Integer getSucursalOrigenId() {
        return sucursalOrigenId;
    }

    public void setSucursalOrigenId(Integer sucursalOrigenId) {
        this.sucursalOrigenId = sucursalOrigenId;
    }

    public Integer getSucursalDestinoId() {
        return sucursalDestinoId;
    }

    public void setSucursalDestinoId(Integer sucursalDestinoId) {
        this.sucursalDestinoId = sucursalDestinoId;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaTransferencia() {
        return fechaTransferencia;
    }

    public void setFechaTransferencia(LocalDateTime fechaTransferencia) {
        this.fechaTransferencia = fechaTransferencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}