package com.example.demo.service;

import com.example.demo.model.DashboardResumen;
import com.example.demo.model.Interaccion;
import com.example.demo.model.MetricaItem;

import java.util.List;

public interface InteraccionService {
    List<Interaccion> listarAgrupadasPorPersona(String estado, String busqueda);

    List<Interaccion> listarUltimas(int limite);

    List<Interaccion> historialPersona(Long personaId);

    Interaccion registrarNueva(String perNombre, String perApellido, String perDNI, Long perCanalInicialFK, String perTelefono);

    Interaccion agregarHistorial(Long personaId, Long canalId, String descripcion);

    DashboardResumen obtenerResumen();

    List<MetricaItem> interaccionesPorCanal();

    List<MetricaItem> personasPorEstado();
}
