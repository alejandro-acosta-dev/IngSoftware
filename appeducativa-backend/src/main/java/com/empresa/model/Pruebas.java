package com.empresa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pruebas")
public class Pruebas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_creacion")
    private String FechaCreacion;

    @Column(name = "usuario_id")
    private Long UsuarioId;

    private Long Puntaje;

    public Pruebas(Long id, String fechaCreacion, Long puntaje, Long usuarioId) {
        this.id = id;
        this.FechaCreacion = fechaCreacion;
        this.UsuarioId = usuarioId;
        this.Puntaje = puntaje;
    }

    public Pruebas() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return UsuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.UsuarioId = usuarioId;
    }

    public String getFechaCreacion() {
        return FechaCreacion;
    }

    public void setFechaCreacion(String FechaCreacion) {
        this.FechaCreacion = FechaCreacion;
    }

    public Long getPuntaje() {
        return Puntaje;
    }

    public void setPuntaje(Long puntaje) {
        this.Puntaje = puntaje;
    }

    @Override
    public String toString() {
        return "Pruebas [id=" + id + ", usuarioId=" + UsuarioId + ", FechaCreacion=" + FechaCreacion + ", Puntaje="
                + Puntaje + "]";
    }

}
