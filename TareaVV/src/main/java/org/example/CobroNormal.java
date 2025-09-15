package org.example;

public class CobroNormal implements PoliticaCobro {
    @Override
    public double aplicarPolitica(double costo, String tipoCliente) {
        return costo; // no aplica descuentos ni recargos
    }
}