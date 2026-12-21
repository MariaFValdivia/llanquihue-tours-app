package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;

public class Reserva implements Registrable {

    private int idReserva;
    private Cliente cliente;
    private ServicioTuristico servicio;
    private int cantidadPersonas;
    private String fecha;

    public Reserva(int idReserva, Cliente cliente, ServicioTuristico servicio, int cantidadPersonas, String fecha) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.servicio = servicio;
        this.cantidadPersonas = cantidadPersonas;
        this.fecha = fecha;
    }

    public double calcularTotal() {
        return servicio.getCostoServicio() * cantidadPersonas;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ServicioTuristico getServicio() {
        return servicio;
    }

    public void setServicio(ServicioTuristico servicio) {
        this.servicio = servicio;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public void registrar() {
        System.out.println("Reserva #" + idReserva + " registrada para " + cliente.getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "[RESERVA #" + idReserva + "] Fecha: " + fecha
                + " | Cliente: " + cliente.getNombre()
                + " | Servicio: " + servicio.getNombreServicio()
                + " | Personas: " + cantidadPersonas
                + " | Total: $" + calcularTotal();
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
