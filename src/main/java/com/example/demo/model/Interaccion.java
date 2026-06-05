package com.example.demo.model;

import java.time.LocalDate;

public class Interaccion {
    private Long id;
    private Persona persona;
    private Canal canal;
    private String contactoCanal;
    private String descripcion;
    private LocalDate fechaHora;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Canal getCanal() {
        return canal;
    }

    public void setCanal(Canal canal) {
        this.canal = canal;
    }

    public String getContactoCanal() {
        return contactoCanal;
    }

    public void setContactoCanal(String contactoCanal) {
        this.contactoCanal = contactoCanal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDate fechaHora) {
        this.fechaHora = fechaHora;
    }
}
