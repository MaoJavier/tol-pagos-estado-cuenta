package com.tol.pagos.domain.model;

public class EstadoCuenta {
    private String nombre;
    private double deuda;
    private String estado;

    public EstadoCuenta(String nombre, double deuda, String estado) {
        this.nombre = nombre;
        this.deuda = deuda;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDeuda() {
        return deuda;
    }

    public void setDeuda(double deuda) {
        this.deuda = deuda;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
