package org.example;

public class Procedimiento extends Atencion {
    private boolean conAnestesia;

    public Procedimiento(boolean conAnestesia) {
        super("Procedimiento", 60, 100.0);
        this.conAnestesia = conAnestesia;
    }

    public boolean isConAnestesia() {
        return conAnestesia;
    }

    public void setConAnestesia(boolean conAnestesia) {
        this.conAnestesia = conAnestesia;
    }

    @Override
    public double calcularCostoFinal() {
        if (conAnestesia) {
            return getCosto() + 30.0; // costo extra por anestesia
        }
        return getCosto();
    }
}