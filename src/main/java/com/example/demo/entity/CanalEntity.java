package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CANAL")
public class CanalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCanal")
    private Long idCanal;

    @Column(name = "canNombre", nullable = false, unique = true)
    private String canNombre;

    @Column(name = "canDescripcion")
    private String canDescripcion;

    public Long getId() {
        return idCanal;
    }

    public void setId(Long id) {
        this.idCanal = id;
    }

    public Long getIdCanal() {
        return idCanal;
    }

    public void setIdCanal(Long idCanal) {
        this.idCanal = idCanal;
    }

    public String getNombre() {
        return canNombre;
    }

    public void setNombre(String nombre) {
        this.canNombre = nombre;
    }

    public String getCanNombre() {
        return canNombre;
    }

    public void setCanNombre(String canNombre) {
        this.canNombre = canNombre;
    }

    public String getDescripcion() {
        return canDescripcion;
    }

    public void setDescripcion(String descripcion) {
        this.canDescripcion = descripcion;
    }

    public String getCanDescripcion() {
        return canDescripcion;
    }

    public void setCanDescripcion(String canDescripcion) {
        this.canDescripcion = canDescripcion;
    }
}
