package org.example;

public class SistemaClinica {
    // variables para guardar las citas (maximo 5 citas)
    private Cita cita1;
    private Cita cita2;

    private int totalCitas;

    public SistemaClinica() {
        totalCitas = 0;
    }

    // metodo para agendar una nueva cita
    public void agendarCita(String cliente, String fecha, Atencion atencion, String tipoCliente) {
        if (totalCitas >= 2) {
            System.out.println("No se pueden agendar mas citas");
            return;
        }

        Cita nuevaCita = new Cita(cliente, fecha, atencion);
        nuevaCita.calcularCosto(tipoCliente);

        totalCitas = totalCitas + 1;

        // asignar la cita a una variable
        if (totalCitas == 1) {
            cita1 = nuevaCita;
        } else if (totalCitas == 2) {
            cita2 = nuevaCita;
        }

        System.out.println("Cita agendada exitosamente! ID: " + nuevaCita.getId());
    }

    // metodo para mostrar todas las citas
    public void mostrarCitas() {
        System.out.println("\n TODAS LAS CITAS PROGRAMADAS");

        if (totalCitas == 0) {
            System.out.println("No hay citas programadas");
            return;
        }

        if (cita1 != null) {
            cita1.mostrarResumen();
        }
        if (cita2 != null) {
            cita2.mostrarResumen();
        }

    }

    // metodo para cambiar el estado de una cita
    public void cambiarEstado(int id, String nuevoEstado) {
        boolean encontrada = false;

        if (cita1 != null && cita1.getId() == id) {
            cita1.setEstado(nuevoEstado);
            encontrada = true;
        } else if (cita2 != null && cita2.getId() == id) {
            cita2.setEstado(nuevoEstado);
            encontrada = true;
        }

        if (encontrada) {
            System.out.println("Estado actualizado a: " + nuevoEstado);
        } else {
            System.out.println("Cita no encontrada");
        }
    }

    // metodo para buscar una cita por ID
    public Cita buscarCita(int id) {
        if (cita1 != null && cita1.getId() == id) {
            return cita1;
        } else if (cita2 != null && cita2.getId() == id) {
            return cita2;
        }

        return null;
    }
}