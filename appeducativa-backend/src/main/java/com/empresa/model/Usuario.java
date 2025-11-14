package com.empresa.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    
    private Long id;

    @Column(length = 20, unique = true)    
    private String nombre;

    @Column(length = 60)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)    
    private String clave;
    private boolean activo;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Rol> roles = new ArrayList<>();

    public Usuario() {
        roles = new ArrayList<>();
    }

    public Usuario(Long id, String nombre, String clave, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.clave = clave;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Rol> getRoles() {
        return roles;
    }

    public void setRoles(List<Rol> roles) {
        this.roles.clear();
        if (roles != null) {
            roles.forEach(this::addRol); // siempre sincroniza
        }
    }

    // helper para mantener la consistencia bidireccional
    public void addRol(Rol rol) {
        roles.add(rol);
        rol.setUsuario(this);
    }
    
    public void removeRol(Rol rol) {
        roles.remove(rol);
        rol.setUsuario(null);
    }    
}
