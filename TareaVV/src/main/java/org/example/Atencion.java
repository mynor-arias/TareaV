package org.example;

// Clase abstracta para las atenciones
public abstract class Atencion {
    private String tipo;
    private int duracion;
    private double costo;

    public Atencion(String tipo, int duracion, double costo) {
        this.tipo = tipo;
        this.duracion = duracion;
        this.costo = costo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDuracion() {
        return duracion;
    }

    public double getCosto() {
        return costo;
    }

    // metodo abstracto que cada clase hija debe implementar
    public abstract double calcularCostoFinal();
}
