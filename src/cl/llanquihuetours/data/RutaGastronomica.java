package cl.llanquihuetours.data;

public class RutaGastronomica extends ServicioTuristico {

    private String tipoDeRutaGastronomica;
    private int cantidadDeParadas;
    private String localesVisitados;
    private boolean incluyeAlojamientoExtra;
    private boolean incluyeTransporte;

    public RutaGastronomica (String nombreServicio, String descripcionServicio, String tipoServicio,double costoServicio, boolean estadoServicio, int idServicio,
                             String tipoDeRutaGastronomica,int cantidadDeParadas, String localesVisitados, boolean incluyeAlojamientoExtra
    , boolean incluyeTransporte) {

        super(nombreServicio, descripcionServicio, tipoServicio , costoServicio, estadoServicio, idServicio);
        this.tipoDeRutaGastronomica = tipoDeRutaGastronomica;
        this.cantidadDeParadas = cantidadDeParadas;
        this.localesVisitados = localesVisitados;
        this.incluyeAlojamientoExtra = incluyeAlojamientoExtra;
        this.incluyeTransporte = incluyeTransporte;
    }

    public void informacionRutaGastronomica(){
        System.out.println("======RUTA GASTRONOMICA======" +
        "\n Ruta Gastronomica: " + this.tipoDeRutaGastronomica
        +"\n Cantidad de  locales visitados: "  + this.cantidadDeParadas
        +"\n Locales visitados: " + this.localesVisitados
        +"\n ¿Incluye alojamiento extra?: " + this.incluyeAlojamientoExtra
        +"\n ¿Incluye transporte?: " + this.incluyeTransporte);
    }

    public String getTipoDeRutaGastronomica() {
        return tipoDeRutaGastronomica;
    }

    public void setTipoDeRutaGastronomica(String tipoDeRutaGastronomica) {
        this.tipoDeRutaGastronomica = tipoDeRutaGastronomica;
    }

    public int getCantidadDeParadas() {
        return cantidadDeParadas;
    }

    public void setCantidadDeParadas(int cantidadDeParadas) {
        this.cantidadDeParadas = cantidadDeParadas;
    }

    public String getLocalesVisitados() {
        return localesVisitados;
    }

    public void setLocalesVisitados(String localesVisitados) {
        this.localesVisitados = localesVisitados;
    }

    public boolean isIncluyeAlojamientoExtra() {
        return incluyeAlojamientoExtra;
    }

    public void setIncluyeAlojamientoExtra(boolean incluyeAlojamientoExtra) {
        this.incluyeAlojamientoExtra = incluyeAlojamientoExtra;
    }

    public boolean isIncluyeTransporte() {
        return incluyeTransporte;
    }

    public void setIncluyeTransporte(boolean incluyeTransporte) {
        this.incluyeTransporte = incluyeTransporte;
    }
}
