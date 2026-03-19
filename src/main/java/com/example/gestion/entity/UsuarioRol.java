package com.example.gestion.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario_roles")
@IdClass(UsuarioRolId.class)
public class UsuarioRol {

    @Id
    @Column(name = "idusuario")
    private Integer idUsuario;

    @Id
    @Column(name = "idrol")
    private Integer idRol;

    public UsuarioRol() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }
}