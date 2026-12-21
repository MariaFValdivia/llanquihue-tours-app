package cl.llanquihuetours.data;

import cl.llanquihuetours.utils.RutInvalidoException;
import cl.llanquihuetours.utils.ValidadorRut;

public class Rut {

    private String valor;

    public Rut(String valor) throws RutInvalidoException {
        this.valor = ValidadorRut.validar(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {
        this.valor = ValidadorRut.validar(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}
