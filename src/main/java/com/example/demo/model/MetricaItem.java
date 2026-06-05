package com.example.demo.model;

public class MetricaItem {
    private final String etiqueta;
    private final long valor;
    private final double porcentaje;

    public MetricaItem(String etiqueta, long valor) {
        this(etiqueta, valor, 0);
    }

    public MetricaItem(String etiqueta, long valor, double porcentaje) {
        this.etiqueta = etiqueta;
        this.valor = valor;
        this.porcentaje = porcentaje;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public long getValor() {
        return valor;
    }

    public double getPorcentaje() {
        return porcentaje;
    }
}
