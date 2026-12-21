package cl.llanquihuetours.data;

public class Cliente extends Persona {

    private String correo;
    private String telefono;

    public Cliente(Rut rut, String nombre, String correo, String telefono) {
        super(rut, nombre);
        this.correo = correo;
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] " + getNombre() + " (RUT: " + getRut() + ") | Correo: " + correo + " | Tel: " + telefono;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}
