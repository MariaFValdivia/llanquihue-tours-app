package cl.llanquihuetours.utils;

import cl.llanquihuetours.data.Cliente;
import cl.llanquihuetours.data.ExcursionCultural;
import cl.llanquihuetours.data.GuiaTuristico;
import cl.llanquihuetours.data.PaseoLacuestre;
import cl.llanquihuetours.data.Rut;
import cl.llanquihuetours.data.RutaGastronomica;
import cl.llanquihuetours.model.Registrable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivos {

    public static List<Registrable> cargarServicios(String rutaArchivo) {
        List<Registrable> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] datos = linea.split(";");
                int tipoServicio = Integer.parseInt(datos[0].trim());
                int id = Integer.parseInt(datos[1].trim());
                String nombre = datos[2].trim();
                String descripcion = datos[3].trim();
                double costo = Double.parseDouble(datos[4].trim().replace(",", "."));
                boolean estado = Boolean.parseBoolean(datos[5].trim());

                if (tipoServicio == 1) {
                    int tipoRuta = Integer.parseInt(datos[6].trim());
                    int paradas = Integer.parseInt(datos[7].trim());
                    String locales = datos[8].trim();
                    boolean alojamiento = Boolean.parseBoolean(datos[9].trim());
                    boolean transporte = Boolean.parseBoolean(datos[10].trim());
                    lista.add(new RutaGastronomica(nombre, descripcion, tipoServicio, costo, estado, id,
                            tipoRuta, paradas, locales, alojamiento, transporte));
                } else if (tipoServicio == 2) {
                    int tipoPaseo = Integer.parseInt(datos[6].trim());
                    String lugar = datos[7].trim();
                    String embarcacion = datos[8].trim();
                    int personas = Integer.parseInt(datos[9].trim());
                    lista.add(new PaseoLacuestre(nombre, descripcion, tipoServicio, costo, estado, id,
                            tipoPaseo, lugar, embarcacion, personas));
                } else if (tipoServicio == 3) {
                    int tipoExcursion = Integer.parseInt(datos[6].trim());
                    String lugar = datos[7].trim();
                    boolean historico = Boolean.parseBoolean(datos[8].trim());
                    boolean transporte = Boolean.parseBoolean(datos[9].trim());
                    boolean comida = Boolean.parseBoolean(datos[10].trim());
                    lista.add(new ExcursionCultural(nombre, descripcion, tipoServicio, costo, estado, id,
                            tipoExcursion, lugar, historico, transporte, comida));
                }
            }
        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Error al leer " + rutaArchivo + ": " + e.getMessage());
        }

        return lista;
    }

    public static List<Registrable> cargarGuias(String rutaArchivo) {
        List<Registrable> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] datos = linea.split(";");
                String tipo = datos[0].trim();

                try {
                    if (tipo.equalsIgnoreCase("GUIA")) {
                        Rut rut = new Rut(datos[1].trim());
                        String nombre = datos[2].trim();
                        String idioma = datos[3].trim();
                        int experiencia = Integer.parseInt(datos[4].trim());
                        lista.add(new GuiaTuristico(rut, nombre, idioma, experiencia));
                    } else if (tipo.equalsIgnoreCase("CLIENTE")) {
                        Rut rut = new Rut(datos[1].trim());
                        String nombre = datos[2].trim();
                        String correo = datos[3].trim();
                        String telefono = datos[4].trim();
                        lista.add(new Cliente(rut, nombre, correo, telefono));
                    }
                } catch (RutInvalidoException e) {
                    System.out.println("RUT inválido en " + rutaArchivo + ": " + e.getMessage());
                }
            }
        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Error al leer " + rutaArchivo + ": " + e.getMessage());
        }

        return lista;
    }
}
