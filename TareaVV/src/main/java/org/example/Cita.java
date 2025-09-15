package org.example;

public class Cita {
    private static int contador = 1;

    private int id;
    private String cliente;
    private String fecha;
    private Atencion atencion;
    private String estado;
    private double costoFinal;

    public Cita(String cliente, String fecha, Atencion atencion) {
        this.id = contador;
        contador = contador + 1;
        this.cliente = cliente;
        this.fecha = fecha;
        this.atencion = atencion;
        this.estado = "programada";
    }

    // getters y setters
    public int getId() {return id;}

    public String getCliente() {return cliente;}

    public void setCliente(String cliente) {this.cliente = cliente;}

    public String getFecha() {return fecha;}

    public void setFecha(String fecha) {this.fecha = fecha;}

    public Atencion getAtencion() {return atencion;}

    public void setAtencion(Atencion atencion) {this.atencion = atencion;}

    public String getEstado() {return estado;}

    public void setEstado(String estado) {this.estado = estado;}

    public double getCostoFinal() {return costoFinal;}

    // metodo para calcular el costo con politicas
    public void calcularCosto(String tipoCliente) {
        double costoBase = atencion.calcularCostoFinal();

        if (tipoCliente.equals("tercera edad") || tipoCliente.equals("estudiante")) {
            CobroConDescuento descuento = new CobroConDescuento();
            this.costoFinal = descuento.aplicarPolitica(costoBase, tipoCliente);
        } else if (tipoCliente.equals("horario pico") || tipoCliente.equals("fin de semana")) {
            CobroConRecargo recargo = new CobroConRecargo();
            this.costoFinal = recargo.aplicarPolitica(costoBase, tipoCliente);
        } else {
            CobroNormal normal = new CobroNormal();
            this.costoFinal = normal.aplicarPolitica(costoBase, tipoCliente);
        }
    }

    // metodo para mostrar resumen de la cita
    public void mostrarResumen() {
        System.out.println("RESUMEN DE CITA");
        System.out.println("ID: " + id);
        System.out.println("Cliente: " + cliente);
        System.out.println("Fecha: " + fecha);
        System.out.println("Tipo: " + atencion.getTipo());
        System.out.println("Duracion: " + atencion.getDuracion() + " min");
        System.out.println("Estado: " + estado);
        System.out.println("Costo: Q" + costoFinal);
        System.out.println (" ");
    }
}