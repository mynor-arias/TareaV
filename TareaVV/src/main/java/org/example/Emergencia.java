package org.example;

public class Emergencia extends Atencion {
    private int urgencia; // nivel de 1 a 5

    public Emergencia(int urgencia) {
        super("Emergencia", 45, 80.0);
        this.urgencia = urgencia;
    }

    public int getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(int urgencia) {
        this.urgencia = urgencia;
    }

    @Override
    public double calcularCostoFinal() {
        // costo aumenta segun nivel de urgencia
        return getCosto() + (urgencia * 10);
    }
}