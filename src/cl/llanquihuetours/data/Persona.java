package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;

public abstract class Persona implements Registrable {

    private Rut rut;
    private String nombre;

    public Persona(Rut rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre;
    }
}
