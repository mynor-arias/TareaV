package org.example;

public class Grooming extends Atencion {
    private String tamano; // pequeno, mediano, grande

    public Grooming(String tamano) {
        super("Grooming", 90, 25.0);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public double calcularCostoFinal() {
        double costoFinal = getCosto();

        if (tamano.equals("mediano")) {
            costoFinal = costoFinal + 8;
        } else if (tamano.equals("grande")) {
            costoFinal = costoFinal + 15;
        }
        // si es pequeno no se cobra extra

        return costoFinal;
    }
}