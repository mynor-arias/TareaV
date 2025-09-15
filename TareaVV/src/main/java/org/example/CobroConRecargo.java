package org.example;

public class CobroConRecargo implements PoliticaCobro {
    @Override
    public double aplicarPolitica(double costo, String tipoCliente) {
        if (tipoCliente.equals("horario pico")) {
            return costo * 1.2; // 20% recargo
        } else if (tipoCliente.equals("fin de semana")) {
            return costo * 1.15; // 15% recargo
        }
        return costo;
    }
}