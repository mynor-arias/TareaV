package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE AGENDAMIENTO - CLINICA VETERINARIA");

        // crear el sistema
        SistemaClinica sistema = new SistemaClinica();

        // crear diferentes tipos de atencion
        Consulta consulta = new Consulta(true);
        Procedimiento procedimiento = new Procedimiento(false);
        Emergencia emergencia = new Emergencia(3);
        Grooming grooming = new Grooming("mediano");

        // agendar las citas con diferentes tipos de cliente
        sistema.agendarCita("Juan Perez", "2024-11-15 09:00", consulta, "tercera edad");
        sistema.agendarCita("Maria Lopez", "2024-11-15 10:00", procedimiento, "normal");
        sistema.agendarCita("Carlos Rodriguez", "2024-11-15 14:00", emergencia, "horario pico");

        // mostrar todas las citas
        sistema.mostrarCitas();

        // cambiar estado de una cita
        System.out.println("\nCambiando estado de cita 1 a confirmada...");
        sistema.cambiarEstado(1, "confirmada");


    }
}