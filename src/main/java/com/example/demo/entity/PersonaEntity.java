package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PERSONA")
public class PersonaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPersona")
    private Long idPersona;

    @Column(name = "perEstado", nullable = false)
    private String perEstado;

    @Column(name = "perDNI", nullable = false, length = 8)
    private String perDNI;

    @Column(name = "perNombre", nullable = false)
    private String perNombre;

    @Column(name = "perApellido", nullable = false)
    private String perApellido;

    @Column(name = "perTelefono")
    private String perTelefono;

    @Column(name = "perEmail")
    private String perEmail;

    @Column(name = "perDireccion")
    private String perDireccion;

    @Column(name = "perCanalNombre")
    private String perCanalNombre;

    @Column(name = "perCanalInicialFK")
    private Long perCanalInicialFK;

    public Long getId() {
        return idPersona;
    }

    public void setId(Long id) {
        this.idPersona = id;
    }

    public Long getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }

    public String getDni() {
        return perDNI;
    }

    public void setDni(String dni) {
        this.perDNI = dni;
    }

    public String getNombre() {
        return perNombre;
    }

    public void setNombre(String nombre) {
        this.perNombre = nombre;
    }

    public String getApellido() {
        return perApellido;
    }

    public void setApellido(String apellido) {
        this.perApellido = apellido;
    }

    public String getCelular() {
        return perTelefono;
    }

    public void setCelular(String celular) {
        this.perTelefono = celular;
    }

    public String getCorreo() {
        return perEmail;
    }

    public void setCorreo(String correo) {
        this.perEmail = correo;
    }

    public String getDireccionEnvio() {
        return perDireccion;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.perDireccion = direccionEnvio;
    }

    public String getPerEstado() {
        return perEstado;
    }

    public void setPerEstado(String perEstado) {
        this.perEstado = perEstado;
    }

    public String getPerDNI() {
        return perDNI;
    }

    public void setPerDNI(String perDNI) {
        this.perDNI = perDNI;
    }

    public String getPerNombre() {
        return perNombre;
    }

    public void setPerNombre(String perNombre) {
        this.perNombre = perNombre;
    }

    public String getPerApellido() {
        return perApellido;
    }

    public void setPerApellido(String perApellido) {
        this.perApellido = perApellido;
    }

    public String getPerTelefono() {
        return perTelefono;
    }

    public void setPerTelefono(String perTelefono) {
        this.perTelefono = perTelefono;
    }

    public String getPerEmail() {
        return perEmail;
    }

    public void setPerEmail(String perEmail) {
        this.perEmail = perEmail;
    }

    public String getPerDireccion() {
        return perDireccion;
    }

    public void setPerDireccion(String perDireccion) {
        this.perDireccion = perDireccion;
    }

    public String getPerCanalNombre() {
        return perCanalNombre;
    }

    public void setPerCanalNombre(String perCanalNombre) {
        this.perCanalNombre = perCanalNombre;
    }

    public Long getPerCanalInicialFK() {
        return perCanalInicialFK;
    }

    public void setPerCanalInicialFK(Long perCanalInicialFK) {
        this.perCanalInicialFK = perCanalInicialFK;
    }
}
