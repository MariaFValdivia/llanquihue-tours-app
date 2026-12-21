package cl.llanquihuetours.data;

public class GuiaTuristico extends Persona {

    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico(Rut rut, String nombre, String idioma, int aniosExperiencia) {
        super(rut, nombre);
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public void registrar() {
        System.out.println("Guía turístico registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "[GUÍA TURÍSTICO] " + getNombre() + " (RUT: " + getRut() + ") | Idioma: " + idioma + " | Experiencia: " + aniosExperiencia + " años";
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
