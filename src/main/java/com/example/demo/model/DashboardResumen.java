package com.example.demo.model;

public class DashboardResumen {
    private final long totalClientes;
    private final long totalInteresados;
    private final long totalDescartados;
    private final long interaccionesDelDia;
    private final String canalMasUtilizado;

    public DashboardResumen(long totalClientes, long totalInteresados, long totalDescartados, long interaccionesDelDia, String canalMasUtilizado) {
        this.totalClientes = totalClientes;
        this.totalInteresados = totalInteresados;
        this.totalDescartados = totalDescartados;
        this.interaccionesDelDia = interaccionesDelDia;
        this.canalMasUtilizado = canalMasUtilizado;
    }

    public long getTotalClientes() {
        return totalClientes;
    }

    public long getTotalInteresados() {
        return totalInteresados;
    }

    public long getTotalDescartados() {
        return totalDescartados;
    }

    public long getInteraccionesDelDia() {
        return interaccionesDelDia;
    }

    public String getCanalMasUtilizado() {
        return canalMasUtilizado;
    }
}
