package cl.llanquihuetours.data;

public class RutaGastronomica extends ServicioTuristico {

    private int tipoDeRutaGastronomica;
    private int cantidadDeParadas;
    private String localesVisitados;
    private boolean incluyeAlojamientoExtra;
    private boolean incluyeTransporte;

    protected String convertirRutaGastronomica(int tipo) {
        switch (tipo) {
            case 1: return "Buffet";
            case 2: return "Cata de Vinos";
            case 3: return "Comida local";
            case 4: return "Degustación de quesos";
            case 5: return "Brunch";
            default: return "Tipo no especificado";
        }
    }

    public RutaGastronomica(String nombreServicio, String descripcionServicio, int tipoServicio, double costoServicio, boolean estadoServicio, int idServicio,
                            int tipoDeRutaGastronomica, int cantidadDeParadas, String localesVisitados, boolean incluyeAlojamientoExtra,
                            boolean incluyeTransporte) {
        super(nombreServicio, descripcionServicio, tipoServicio, costoServicio, estadoServicio, idServicio);
        this.tipoDeRutaGastronomica = tipoDeRutaGastronomica;
        this.cantidadDeParadas = cantidadDeParadas;
        this.localesVisitados = localesVisitados;
        this.incluyeAlojamientoExtra = incluyeAlojamientoExtra;
        this.incluyeTransporte = incluyeTransporte;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("======RUTA GASTRONOMICA======"
                + "\n Ruta Gastronomica: " + convertirRutaGastronomica(this.tipoDeRutaGastronomica)
                + "\n Cantidad de locales visitados: " + this.cantidadDeParadas
                + "\n Locales visitados: " + this.localesVisitados
                + "\n ¿Incluye alojamiento extra?: " + convertirASiNo(this.incluyeAlojamientoExtra)
                + "\n ¿Incluye transporte?: " + convertirASiNo(this.incluyeTransporte));
    }

    @Override
    public void registrar() {
        System.out.println("Ruta gastronómica registrada: " + this.nombreServicio);
    }

    @Override
    public String mostrarDatos() {
        return "[RUTA GASTRONÓMICA #" + idServicio + "] " + nombreServicio
                + " | Tipo: " + convertirRutaGastronomica(tipoDeRutaGastronomica)
                + " | Locales (" + cantidadDeParadas + "): " + localesVisitados
                + " | Transporte: " + convertirASiNo(incluyeTransporte)
                + " | Valor: " + formatoPesos.format(costoServicio);
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }

    public int getTipoDeRutaGastronomica() {
        return tipoDeRutaGastronomica;
    }

    public void setTipoDeRutaGastronomica(int tipoDeRutaGastronomica) {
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

