package cl.llanquihuetours.data;

public class ExcursionCultural extends ServicioTuristico {

    private  String tipoExcursion;
    private String lugarDeVisita;
    private boolean lugarHistorico;
    private boolean excursionTansporte;
    private boolean excursionComida;

    public ExcursionCultural(String nombreServicio, String descripcionServicio, String tipoServicio, double costoServicio, boolean estadoServicio, int idServicio, String tipoExcursion, String lugarDeVisita, boolean lugarHistorico, boolean excursionTansporte, boolean excursionComida) {
        super(nombreServicio, descripcionServicio, tipoServicio, costoServicio, estadoServicio, idServicio);
        this.tipoExcursion = tipoExcursion;
        this.lugarDeVisita = lugarDeVisita;
        this.lugarHistorico = lugarHistorico;
        this.excursionTansporte = excursionTansporte;
        this.excursionComida = excursionComida;
    }

    public void informacionExcursionCultural(){
        System.out.println("======EXCURSION CULTURAL======"
        + "\n Tipo de excursion: " + this.tipoExcursion
        + "\n  Lugar de visita: " + this.lugarDeVisita
        + "\n ¿Es un lugar histórico?" + this.lugarHistorico
        + "\n ¿Incluye transporte?" + this.excursionTansporte
        + "\n ¿Incluye Comida?" + this.excursionComida);
    }

    public String getTipoExcursion() {
        return tipoExcursion;
    }

    public void setTipoExcursion(String tipoExcursion) {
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

    public boolean isExcursionTansporte() {
        return excursionTansporte;
    }

    public void setExcursionTansporte(boolean excursionTansporte) {
        this.excursionTansporte = excursionTansporte;
    }

    public boolean isExcursionComida() {
        return excursionComida;
    }

    public void setExcursionComida(boolean excursionComida) {
        this.excursionComida = excursionComida;
    }
}
