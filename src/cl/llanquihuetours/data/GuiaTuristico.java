package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;

public class GuiaTuristico implements Registrable {
    private String rut;
    private String nombre;
    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico(String rut, String nombre, String idioma, int aniosExperiencia) {
        this.rut = rut;
        this.nombre = nombre;
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getRut() { return rut; }
    public String getNombre() { return nombre; }
    public String getIdioma() { return idioma; }
    public int getAniosExperiencia() { return aniosExperiencia; }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] " + nombre + " (RUT: " + rut + ")"
                + " | Idioma: " + idioma + " | Experiencia: " + aniosExperiencia + " años";
    }
}