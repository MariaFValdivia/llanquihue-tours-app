package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;
import cl.llanquihuetours.utils.LectorArchivos;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        cargarDesdeArchivos();
    }

    private void cargarDesdeArchivos() {
        entidades.addAll(LectorArchivos.cargarServicios("resources/servicios.txt"));
        entidades.addAll(LectorArchivos.cargarGuias("resources/personas.txt"));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidad.registrar();
            entidades.add(entidad);
        }
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public List<Registrable> buscarPorTexto(String texto) {
        List<Registrable> resultados = new ArrayList<>();
        String criterio = texto.trim().toLowerCase();

        for (Registrable item : entidades) {
            if (item.mostrarDatos().toLowerCase().contains(criterio)) {
                resultados.add(item);
            }
        }
        return resultados;
    }

    public String obtenerResumen(List<Registrable> lista) {
        if (lista.isEmpty()) {
            return "No se encontraron registros.";
        }

        StringBuilder sb = new StringBuilder();
        int totalServicios = 0;
        int totalGuias = 0;
        int totalClientes = 0;
        int totalReservas = 0;

        sb.append("=== REGISTRO LLANQUIHUE TOURS ===\n\n");

        for (Registrable item : lista) {
            sb.append("• ").append(item.mostrarDatos()).append("\n");

            if (item instanceof RutaGastronomica) {
                totalServicios++;
                RutaGastronomica rg = (RutaGastronomica) item;
                if (rg.isIncluyeTransporte()) {
                    sb.append("   -> Logística: Incluye traslado entre paradas.\n");
                }
            } else if (item instanceof PaseoLacuestre) {
                totalServicios++;
                PaseoLacuestre pl = (PaseoLacuestre) item;
                sb.append("   -> Seguridad: Chalecos salvavidas para ")
                        .append(pl.getCantidadDePersonas()).append(" pasajeros.\n");
            } else if (item instanceof ExcursionCultural) {
                totalServicios++;
                ExcursionCultural ec = (ExcursionCultural) item;
                if (ec.isLugarHistorico()) {
                    sb.append("   -> Patrimonio: Sitio histórico protegido.\n");
                }
            } else if (item instanceof GuiaTuristico) {
                totalGuias++;
                GuiaTuristico gt = (GuiaTuristico) item;
                if (gt.getAniosExperiencia() >= 5) {
                    sb.append("   -> Categoría: Guía Senior.\n");
                }
            } else if (item instanceof Cliente) {
                totalClientes++;
            } else if (item instanceof Reserva) {
                totalReservas++;
            }
            sb.append("\n");
        }

        sb.append("----------------------------------\n");
        sb.append("Servicios: ").append(totalServicios)
                .append(" | Guías: ").append(totalGuias)
                .append(" | Clientes: ").append(totalClientes)
                .append(" | Reservas: ").append(totalReservas).append("\n");

        return sb.toString();
    }

    public String obtenerResumenCompleto() {
        return obtenerResumen(entidades);
    }
}
