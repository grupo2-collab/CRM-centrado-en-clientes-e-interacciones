package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "INTERACCION")
public class InteraccionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idInteraccion")
    private Long idInteraccion;

    @Column(name = "intFecha", nullable = false)
    private LocalDate intFecha;

    @Column(name = "intDescripcion", nullable = false, length = 1000)
    private String intDescripcion;

    @Column(name = "idPersonaFK", nullable = false)
    private Long idPersonaFK;

    @Column(name = "idCanalFK", nullable = false)
    private Long idCanalFK;

    public Long getId() {
        return idInteraccion;
    }

    public void setId(Long id) {
        this.idInteraccion = id;
    }

    public Long getIdInteraccion() {
        return idInteraccion;
    }

    public void setIdInteraccion(Long idInteraccion) {
        this.idInteraccion = idInteraccion;
    }

    public LocalDate getIntFecha() {
        return intFecha;
    }

    public void setIntFecha(LocalDate intFecha) {
        this.intFecha = intFecha;
    }

    public String getIntDescripcion() {
        return intDescripcion;
    }

    public void setIntDescripcion(String intDescripcion) {
        this.intDescripcion = intDescripcion;
    }

    public Long getIdPersonaFK() {
        return idPersonaFK;
    }

    public void setIdPersonaFK(Long idPersonaFK) {
        this.idPersonaFK = idPersonaFK;
    }

    public Long getIdCanalFK() {
        return idCanalFK;
    }

    public void setIdCanalFK(Long idCanalFK) {
        this.idCanalFK = idCanalFK;
    }

    public String getDescripcion() {
        return intDescripcion;
    }

    public void setDescripcion(String descripcion) {
        this.intDescripcion = descripcion;
    }

    public LocalDate getFechaHora() {
        return intFecha;
    }

    public void setFechaHora(LocalDate fechaHora) {
        this.intFecha = fechaHora;
    }
}
