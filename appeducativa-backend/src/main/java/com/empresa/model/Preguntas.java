package com.empresa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "preguntas")
public class Preguntas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String Enunciado;

    @Column(name = "tipo_pregunta_id")
    private Long tipoPregunta;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String getEnunciado() {
        return Enunciado;
    }

    public void setEnunciado(String enunciado) {
        Enunciado = enunciado;
    }

    public Long getTipoPregunta() {
        return tipoPregunta;
    }

    public void setTipoPregunta(Long tipoPregunta) {
        this.tipoPregunta = tipoPregunta;
    }

    public Preguntas() {
    }

    public Preguntas(Long id, String enunciado) {
        this.Id = id;
        Enunciado = enunciado;
    }

}
