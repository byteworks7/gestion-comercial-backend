package com.example.gestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TransferenciaRequest {

    @NotBlank(message = "El número de transferencia es obligatorio")
    @Size(max = 30)
    private String numeroTransferencia;

    @NotNull(message = "La sucursal origen es obligatoria")
    private Integer sucursalOrigenId;

    @NotNull(message = "La sucursal destino es obligatoria")
    private Integer sucursalDestinoId;

    @NotNull(message = "El usuario es obligatorio")
    private Integer idUsuario;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 20)
    private String estado;

    @Size(max = 255)
    private String observacion;

    public TransferenciaRequest() {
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