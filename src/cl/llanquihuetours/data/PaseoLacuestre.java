package cl.llanquihuetours.data;

public class PaseoLacuestre extends ServicioTuristico {

    private int tipoDePaseo;
    private String lugarPaseo;
    private String tipoEmbarcacion;
    private int cantidadDePersonas;

    protected String convertirTipoDePaseo(int tipo) {
        switch (tipo) {
            case 1: return "Paseo Terrestre";
            case 2: return "Paseo acuático";
            case 3: return "Paseo aéreo";
            default: return "Tipo no especificado";
        }
    }

    public PaseoLacuestre(String nombreServicio, String descripcionServicio, int tipoServicio, double costoServicio, boolean estadoServicio, int idServicio,
                          int tipoDePaseo, String lugarPaseo, String tipoEmbarcacion, int cantidadDePersonas) {
        super(nombreServicio, descripcionServicio, tipoServicio, costoServicio, estadoServicio, idServicio);
        this.tipoDePaseo = tipoDePaseo;
        this.lugarPaseo = lugarPaseo;
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.cantidadDePersonas = cantidadDePersonas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("====== PASEO LACUESTRE ======"
                + "\n Tipo de paseo: " + convertirTipoDePaseo(this.tipoDePaseo)
                + "\n Lugar de paseo: " + this.lugarPaseo
                + "\n Tipo de embarcacion: " + this.tipoEmbarcacion
                + "\n Cantidad de personas: " + this.cantidadDePersonas);
    }

    @Override
    public void registrar() {
        System.out.println("Paseo lacuestre registrado: " + this.nombreServicio);
    }

    @Override
    public String mostrarDatos() {
        return "[PASEO LACUESTRE #" + idServicio + "] " + nombreServicio
                + " | Tipo: " + convertirTipoDePaseo(tipoDePaseo)
                + " | Lugar: " + lugarPaseo
                + " | Embarcación: " + tipoEmbarcacion + " (Máx. " + cantidadDePersonas + " pers.)"
                + " | Valor: " + formatoPesos.format(costoServicio);
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }

    public int getTipoDePaseo() {
        return tipoDePaseo;
    }

    public void setTipoDePaseo(int tipoDePaseo) {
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
