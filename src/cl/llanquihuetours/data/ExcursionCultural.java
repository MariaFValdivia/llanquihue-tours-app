package cl.llanquihuetours.data;

public class ExcursionCultural extends ServicioTuristico {

    private int tipoExcursion;
    private String lugarDeVisita;
    private boolean lugarHistorico;
    private boolean excursionTansporte;
    private boolean excursionComida;

    protected String convertirTipoDeExcursion(int tipo) {
        switch (tipo) {
            case 1: return "Treking";
            case 2: return "Histórica";
            case 3: return "Acuática";
            default: return "Tipo no especificado";
        }
    }

    public ExcursionCultural(String nombreServicio, String descripcionServicio, int tipoServicio, double costoServicio, boolean estadoServicio, int idServicio,
                             int tipoExcursion, String lugarDeVisita, boolean lugarHistorico, boolean excursionTansporte, boolean excursionComida) {
        super(nombreServicio, descripcionServicio, tipoServicio, costoServicio, estadoServicio, idServicio);
        this.tipoExcursion = tipoExcursion;
        this.lugarDeVisita = lugarDeVisita;
        this.lugarHistorico = lugarHistorico;
        this.excursionTansporte = excursionTansporte;
        this.excursionComida = excursionComida;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("======EXCURSION CULTURAL======"
                + "\n Tipo de excursion: " + convertirTipoDeExcursion(this.tipoExcursion)
                + "\n Lugar de visita: " + this.lugarDeVisita
                + "\n ¿Es un lugar histórico? " + convertirASiNo(this.lugarHistorico)
                + "\n ¿Incluye transporte? " + convertirASiNo(this.excursionTansporte)
                + "\n ¿Incluye Comida? " + convertirASiNo(this.excursionComida));
    }

    @Override
    public void registrar() {
        System.out.println("Excursión cultural registrada: " + this.nombreServicio);
    }

    @Override
    public String mostrarDatos() {
        return "[EXCURSIÓN CULTURAL #" + idServicio + "] " + nombreServicio
                + " | Tipo: " + convertirTipoDeExcursion(tipoExcursion)
                + " | Lugar: " + lugarDeVisita
                + " | Histórico: " + convertirASiNo(lugarHistorico)
                + " | Valor: " + formatoPesos.format(costoServicio);
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }

    public int getTipoExcursion() {
        return tipoExcursion;
    }

    public void setTipoExcursion(int tipoExcursion) {
        this.tipoExcursion = tipoExcursion;
    }

    public String getLugarDeVisita() {
        return lugarDeVisita;
    }

    public void setLugarDeVisita(String lugarDeVisita) {
        this.lugarDeVisita = lugarDeVisita;
    }

    public boolean isLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(boolean lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public boolean isExcursionTransporte() {
        return excursionTansporte;
    }

    public void setExcursionTransporte(boolean excursionTansporte) {
        this.excursionTansporte = excursionTansporte;
    }

    public boolean isExcursionComida() {
        return excursionComida;
    }

    public void setExcursionComida(boolean excursionComida) {
        this.excursionComida = excursionComida;
    }
}

