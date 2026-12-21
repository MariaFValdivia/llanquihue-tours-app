package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;
import java.text.NumberFormat;
import java.util.Locale;

public class ServicioTuristico implements Registrable {

    protected String nombreServicio;
    protected String descripcionServicio;
    protected int tipoServicio;
    protected double costoServicio;
    protected boolean estadoServicio;
    protected int idServicio;

    protected NumberFormat formatoPesos = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

    protected String convertirASiNo(boolean valor) {
        return valor ? "Sí" : "No";
    }

    protected String convertirTipoDeServicio(int tipo) {
        switch (tipo) {
            case 1: return "Ruta Gastronómica";
            case 2: return "Paseo Lacuestre";
            case 3: return "Excursión Cultural";
            default: return "Tipo no especificado";
        }
    }

    public ServicioTuristico(String nombreServicio, String descripcionServicio, int tipoServicio, double costoServicio, boolean estadoServicio, int idServicio) {
        this.nombreServicio = nombreServicio;
        this.descripcionServicio = descripcionServicio;
        this.tipoServicio = tipoServicio;
        this.costoServicio = costoServicio;
        this.estadoServicio = estadoServicio;
        this.idServicio = idServicio;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre Servicio: " + this.nombreServicio
                + "\n Descripción del servicio: " + this.descripcionServicio
                + "\n ¿Está disponible: " + convertirASiNo(this.estadoServicio)
                + "\n Tipo de servicio: " + convertirTipoDeServicio(this.tipoServicio)
                + "\n Costo del servicio: " + formatoPesos.format(this.costoServicio)
                + "\n Estado del servicio: " + this.estadoServicio
                + "\n Id del servicio: " + this.idServicio);
    }

    @Override
    public void registrar() {
        System.out.println("Servicio turístico registrado: " + this.nombreServicio);
    }

    @Override
    public String mostrarDatos() {
        return "[ID: " + idServicio + "] " + nombreServicio
                + " (" + convertirTipoDeServicio(tipoServicio) + ") - "
                + formatoPesos.format(costoServicio)
                + " | Disponible: " + convertirASiNo(estadoServicio);
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getDescripcionServicio() {
        return descripcionServicio;
    }

    public void setDescripcionServicio(String descripcionServicio) {
        this.descripcionServicio = descripcionServicio;
    }

    public int getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(int tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public double getCostoServicio() {
        return costoServicio;
    }

    public void setCostoServicio(double costoServicio) {
        this.costoServicio = costoServicio;
    }

    public boolean isEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(boolean estadoServicio) {
        this.estadoServicio = estadoServicio;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
}
