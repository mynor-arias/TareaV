package org.example;

public class CobroConDescuento implements PoliticaCobro {
    @Override
    public double aplicarPolitica(double costo, String tipoCliente) {
        if (tipoCliente.equals("tercera edad")) {
            return costo * 0.8; // 20% descuento
        } else if (tipoCliente.equals("estudiante")) {
            return costo * 0.85; // 15% descuento
        }
        return costo;
    }
}