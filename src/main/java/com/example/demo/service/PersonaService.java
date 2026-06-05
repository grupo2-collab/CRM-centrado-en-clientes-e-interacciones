package com.example.demo.service;

import com.example.demo.model.Persona;

import java.util.List;

public interface PersonaService {
    List<Persona> listar(String busqueda);

    List<Persona> listarClientes(String busqueda);

    Persona obtener(Long id);

    Persona guardar(Persona persona);

    Persona prepararCompra(Long id);

    Persona cerrarCompra(Long id, Persona datosCompra);

    void descartar(Long id);

    void rescatar(Long id);

    Persona actualizarDatosCliente(Long id, String perDireccion, String perTelefono, String perEmail);

    Persona actualizarIdentidadInteraccion(Long id, String perNombre, String perApellido, String perDNI);
}
