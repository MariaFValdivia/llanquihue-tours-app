package cl.llanquihuetours.data;

import cl.llanquihuetours.model.Registrable;
import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades = new ArrayList<>();

    public GestorEntidades() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        entidades.add(new RutaGastronomica(
                "Ruta del Küchën y Repostería Alemana",
                "Recorrido por cafés históricos y pastelerías tradicionales",
                1, 28000.0, true, 101,
                3, 4, "Frutillar Bajo y Puerto Octay", false, true
        ));

        entidades.add(new RutaGastronomica(
                "Cata de Quesos y Cerveza Artesanal",
                "Degustación guiada en lecherías y cervecerías locales",
                1, 42000.0, true, 102,
                4, 3, "Llanquihue y Nueva Braunau", false, true
        ));

        entidades.add(new PaseoLacuestre(
                "Navegación Lago Llanquihue",
                "Recorrido panorámico frente a los volcanes Osorno y Calbuco",
                2, 35000.0, true, 103,
                2, "Bahía de Puerto Varas", "Catamarán", 15
        ));

        entidades.add(new PaseoLacuestre(
                "Travesía Lago Todos los Santos",
                "Navegación hacia Peulla rodeada de bosque nativo",
                2, 55000.0, true, 104,
                2, "Petrohué", "Lancha rápida", 12
        ));

        entidades.add(new ExcursionCultural(
                "Circuito Patrimonial Colonos Alemanes",
                "Visita guiada por casonas patrimoniales y museos locales",
                3, 22000.0, true, 105,
                2, "Puerto Varas y Frutillar", true, true, false
        ));

        entidades.add(new GuiaTuristico("18.345.678-9", "Camila Soto", "Inglés / Español", 6));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public ArrayList<Registrable> getEntidades() {
        return entidades;
    }

    public String obtenerResumenCompleto() {
        if (entidades.isEmpty()) {
            return "No hay registros en Llanquihue Tours.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== REGISTRO GENERAL LLANQUIHUE TOURS ===\n\n");

        for (Registrable item : entidades) {
            sb.append("• ").append(item.mostrarResumen()).append("\n");

            if (item instanceof RutaGastronomica) {
                RutaGastronomica rg = (RutaGastronomica) item;
                if (rg.isIncluyeTransporte()) {
                    sb.append("   -> Logística: Incluye traslado entre paradas gastronómicas.\n");
                }
            } else if (item instanceof PaseoLacuestre) {
                PaseoLacuestre pl = (PaseoLacuestre) item;
                sb.append("   -> Seguridad Náutica: Verificar chalecos salvavidas para ")
                        .append(pl.getCantidadDePersonas()).append(" pasajeros.\n");
            } else if (item instanceof ExcursionCultural) {
                ExcursionCultural ec = (ExcursionCultural) item;
                if (ec.isLugarHistorico()) {
                    sb.append("   -> Patrimonio: Sitio protegido de interés histórico.\n");
                }
            } else if (item instanceof GuiaTuristico) {
                GuiaTuristico gt = (GuiaTuristico) item;
                if (gt.getAniosExperiencia() >= 5) {
                    sb.append("   -> Personal Senior: Guía habilitado para liderar grupos grandes.\n");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}