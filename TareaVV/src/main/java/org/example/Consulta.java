package org.example;

public class Consulta extends Atencion {
    private boolean esPrimeraVez;

    public Consulta(boolean esPrimeraVez) {
        super("Consulta", 30, 50.0);
        this.esPrimeraVez = esPrimeraVez;
    }

    public boolean isEsPrimeraVez() {
        return esPrimeraVez;
    }

    public void setEsPrimeraVez(boolean esPrimeraVez) {
        this.esPrimeraVez = esPrimeraVez;
    }

    @Override
    public double calcularCostoFinal() {
        if (esPrimeraVez) {
            return getCosto() * 0.9; // descuento 10% si es primera vez
        }
        return getCosto();
    }
}
