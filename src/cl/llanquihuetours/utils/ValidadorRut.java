package cl.llanquihuetours.utils;

public class ValidadorRut {

    public static String validar(String rut) throws RutInvalidoException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        String limpio = rut.trim().replace(".", "").replace("-", "").toUpperCase();
        if (limpio.length() < 8 || limpio.length() > 9) {
            throw new RutInvalidoException("Formato de RUT inválido: " + rut);
        }

        String cuerpo = limpio.substring(0, limpio.length() - 1);
        char dvIngresado = limpio.charAt(limpio.length() - 1);

        try {
            int numero = Integer.parseInt(cuerpo);
            char dvEsperado = calcularDigitoVerificador(numero);
            if (dvIngresado != dvEsperado) {
                throw new RutInvalidoException("Dígito verificador incorrecto para el RUT: " + rut);
            }
        } catch (NumberFormatException e) {
            throw new RutInvalidoException("El cuerpo del RUT debe contener solo números: " + rut);
        }

        return rut.trim();
    }

    private static char calcularDigitoVerificador(int rut) {
        int suma = 0;
        int multiplicador = 2;

        while (rut > 0) {
            suma += (rut % 10) * multiplicador;
            rut /= 10;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }

        int resto = 11 - (suma % 11);
        if (resto == 11) return '0';
        if (resto == 10) return 'K';
        return (char) ('0' + resto);
    }
}
