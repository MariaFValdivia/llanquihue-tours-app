package cl.llanquihuetours.data;

public class PaseoLacuestre extends ServicioTuristico{

    private String tipoDePaseo;
    private String lugarPaseo;
    private String tipoEmbarcacion;
    private int cantidadDePersonas;

    public PaseoLacuestre(String nombreServicio, String descripcionServicio, String tipoServicio, double costoServicio, int estadoServicio, int idServicio,
                               String tipoDePaseo, String lugarPaseo, String tipoEmbarcacion){
        super(nombreServicio, descripcionServicio, tipoServicio , costoServicio, estadoServicio, idServicio);
        this.tipoDePaseo = tipoDePaseo;
        this.lugarPaseo = lugarPaseo;
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.cantidadDePersonas = costoServicio;
    }

    public void informacionPaseoLacuestre(){
        System.out.println("======PASEO LACUESTRE======"
        + "\n Paseo Lacuestre:  "+ nombreServicio
        + "\n Lugar de paseo: " + lugarPaseo
        +  "\n Tipo de embarcacion: " + tipoEmbarcacion
        +  "\n Cantidad de personas: " + cantidadDePersonas);
    }

    public String getTipoDePaseo() {
        return tipoDePaseo;
    }

    public void setTipoDePaseo(String tipoDePaseo) {
        this.tipoDePaseo = tipoDePaseo;
    }

    public String getLugarPaseo() {
        return lugarPaseo;
    }

    public void setLugarPaseo(String lugarPaseo) {
        this.lugarPaseo = lugarPaseo;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public int getCantidadDePersonas() {
        return cantidadDePersonas;
    }

    public void setCantidadDePersonas(int cantidadDePersonas) {
        this.cantidadDePersonas = cantidadDePersonas;
    }
}
