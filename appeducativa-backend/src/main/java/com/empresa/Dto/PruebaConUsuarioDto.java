package com.empresa.Dto;

public class PruebaConUsuarioDto {
    private Long Id;
    private String FechaCreacion;
    private Long Puntaje;
    private Long UsuarioId;
    private String Nombre;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getFechaCreacion() {
        return FechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        FechaCreacion = fechaCreacion;
    }

    public Long getPuntaje() {
        return Puntaje;
    }

    public void setPuntaje(Long puntaje) {
        Puntaje = puntaje;
    }

    public Long getUsuarioId() {
        return UsuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        UsuarioId = usuarioId;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public PruebaConUsuarioDto(Long id, String fechaCreacion, Long puntaje, Long usuarioId, String nombre) {
        Id = id;
        FechaCreacion = fechaCreacion;
        Puntaje = puntaje;
        UsuarioId = usuarioId;
        Nombre = nombre;
    }
}
