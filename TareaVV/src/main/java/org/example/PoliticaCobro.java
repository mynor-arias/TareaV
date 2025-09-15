package org.example;

// Interface para las politicas de cobro
public interface PoliticaCobro {
    double aplicarPolitica(double costo, String tipoCliente);
}