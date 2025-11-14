package com.empresa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "respuestas")
public class Respuestas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String Enunciado;

    private Boolean Correcta;

    @Column(name = "pregunta_id")
    private Long PreguntaId;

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

    public Boolean getCorrecta() {
        return Correcta;
    }

    public void setCorrecta(Boolean correcta) {
        Correcta = correcta;
    }

    public Long getPreguntaId() {
        return PreguntaId;
    }

    public void setPreguntaId(Long preguntaId) {
        PreguntaId = preguntaId;
    }

    public Respuestas() {
    }
    
}
