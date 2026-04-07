package com.example.gestion.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "transferencias")
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtransferencia")
    private Integer idTransferencia;

    @Column(name = "numero_transferencia", nullable = false, length = 30)
    private String numeroTransferencia;

    @Column(name = "idsucursal_origen", nullable = false)
    private Integer sucursalOrigenId;

    @Column(name = "idsucursal_destino", nullable = false)
    private Integer sucursalDestinoId;

    @Column(name = "idusuario", nullable = false)
    private Integer idUsuario;

    @Column(name = "fecha_transferencia", nullable = false, updatable = false)
    private LocalDateTime fechaTransferencia;

    @PrePersist
    public void prePersist() {
        this.fechaTransferencia = LocalDateTime.now();
    }

    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "observacion", length = 255)
    private String observacion;

    public Transferencia() {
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