package com.empresa.Dto;

public class LogDto {
    private String descripcion;
    private String fecha;
    private String nombre; // 👈 correo de usuario responsable

    public LogDto() {
    }

    public LogDto(String descripcion, String fecha, String nombre) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
