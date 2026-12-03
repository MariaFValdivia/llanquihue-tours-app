package cl.llanquihuetours.data;

public class ServicioTuristico {

    protected String nombreServicio;
    protected String descripcionServicio;
    protected String tipoServicio;
    protected double costoServicio;
    protected boolean estadoServicio;
    protected int idServicio;

    public ServicioTuristico(String nombreServicio, String descripcionServicio, String tipoServicio,double costoServicio, boolean estadoServicio, int idServicio) {
        this.nombreServicio = nombreServicio;
        this.descripcionServicio = descripcionServicio;
        this.tipoServicio = tipoServicio;
        this.costoServicio = costoServicio;
        this.estadoServicio = estadoServicio;
        this.idServicio = idServicio;
    }

    public void mostrarInformacion(){
        System.out.println("Nombre Servicio: " + this.nombreServicio
                +  "\n Descripción del servicio: " + this.descripcionServicio
                + "\n Tipo de servicio: " + this.tipoServicio
                + "\n Costo del servicio: " + this.costoServicio
                + "\n Estado del servicio: " + this.estadoServicio
                +  "\n Id del servicio: " + this.idServicio);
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

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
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

