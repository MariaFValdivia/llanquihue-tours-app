package cl.llanquihuetours.model;

import cl.llanquihuetours.data.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionServicios {

    private List<ServicioTuristico> servicios = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public ServicioTuristico crearServicio() {
        boolean estadoServicio = false;
        boolean datoValido = false;

        System.out.print("Ingresa el ID del servicio: ");
        int idServicio = sc.nextInt();
        sc.nextLine();

        System.out.println("Ingresa el nombre del servicio: ");
        String nombreServicio = sc.nextLine();

        System.out.println("Ingresa la descripción del servicio: ");
        String descripcionServicio = sc.nextLine();

        System.out.println("Ingresa el costo del servicio: ");
        double costoServicio = sc.nextDouble();
        sc.nextLine();

        while (!datoValido) {
            System.out.print("¿Está disponible el servicio? (Escriba true para sí o false para no): ");
            try {
                estadoServicio = sc.nextBoolean();
                sc.nextLine();
                datoValido = true;
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar exactamente 'true' o 'false'.");
                sc.nextLine();
            }
        }

        int tipoServicio = 0;
        while (tipoServicio < 1 || tipoServicio > 3) {
            System.out.println("Ingresa el tipo del servicio: \n(1= Ruta Gastronómica, 2= Paseo Lacustre, 3= Excursión Cultural)");
            try {
                tipoServicio = sc.nextInt();
                sc.nextLine();
                if (tipoServicio < 1 || tipoServicio > 3) {
                    System.out.println("Error: Ingresa un número entre 1 y 3.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número entero válido.");
                sc.nextLine();
            }
        }

        ServicioTuristico nuevoServicio = null;

        if (tipoServicio == 1) {
            int tipoDeRutaGastronomica = 0;
            while (tipoDeRutaGastronomica < 1 || tipoDeRutaGastronomica > 5) {
                System.out.println("Ingrese tipo de ruta gastronómica \n(1= Buffet, 2= Cata de vinos, 3= Comida local, 4= Degustación de quesos, 5= Brunch)");
                try {
                    tipoDeRutaGastronomica = sc.nextInt();
                    sc.nextLine();
                    if (tipoDeRutaGastronomica < 1 || tipoDeRutaGastronomica > 5) {
                        System.out.println("Error: Ingresa un número entre 1 y 5.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: Debe ingresar un número válido \n(1= Buffet, 2= Cata de vinos, 3= Comida local, 4= Degustación de quesos, 5= Brunch)");
                    sc.nextLine();
                }
            }

            System.out.println("Ingrese cantidad de locales visitados: ");
            int cantidadDeParadas = sc.nextInt();
            sc.nextLine();

            System.out.println("Ingrese los locales visitados: ");
            String localesVisitados = sc.nextLine();

            boolean incluyeAlojamientoExtra = false;
            boolean alojamientoValido = false;
            while (!alojamientoValido) {
                System.out.println("¿El alojamiento viene incluido? (Escriba true si incluye, de lo contrario escriba false): ");
                try {
                    incluyeAlojamientoExtra = sc.nextBoolean();
                    sc.nextLine();
                    alojamientoValido = true;
                } catch (Exception e) {
                    System.out.println("Debe ingresar 'true' si incluye alojamiento o 'false' si no incluye");
                    sc.nextLine();
                }
            }

            boolean incluyeTransporte = false;
            boolean transporteValido = false;
            while (!transporteValido) {
                System.out.println("¿Incluye transporte? (Escriba 'true' si lo incluye, de caso contrario escribir 'false'): ");
                try {
                    incluyeTransporte = sc.nextBoolean();
                    sc.nextLine();
                    transporteValido = true;
                } catch (Exception e) {
                    System.out.println("Debe ingresar 'true' o 'false'");
                    sc.nextLine();
                }
            }

            nuevoServicio = new RutaGastronomica(
                    nombreServicio,
                    descripcionServicio,
                    tipoServicio,
                    costoServicio,
                    estadoServicio,
                    idServicio,
                    tipoDeRutaGastronomica,
                    cantidadDeParadas,
                    localesVisitados,
                    incluyeAlojamientoExtra,
                    incluyeTransporte
            );
        }
            ServicioTuristico nuevoservicio = null;

            if (tipoServicio == 2) {
                int tipoDePaseo = 0;
                while (tipoDePaseo < 1 || tipoDePaseo > 3) {
                    try{
                    System.out.println("Ingrese el tipo de paseo: (\n 1= Paseo terrestre, 2= Paseo acuático, 3= Paseo aereo)");
                    tipoDePaseo  = sc.nextInt();
                    sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("Error: Ingrese un número válido");
                        sc.nextInt();
                    }
                }
                System.out.println("Ingrese lugar de paseo: ");
                String lugarPaseo = sc.nextLine();
                System.out.println("Ingrese tipo de embarcación; ");
                String tipoEmbarcacion = sc.nextLine();
                int cantidadDePersonas = 0;
                while (cantidadDePersonas < 1 || cantidadDePersonas > 20) {
                    try {
                        System.out.println("Ingrese el cantidad de personas: ");
                        cantidadDePersonas = sc.nextInt();
                    }catch (Exception e) {
                        System.out.println("Ingrese un número válido entre 0 a 20");
                        sc.nextInt();
                    }
                }
                nuevoServicio = new PaseoLacuestre(
                        nombreServicio,
                        descripcionServicio,
                        tipoServicio,
                        costoServicio,
                        estadoServicio,
                        idServicio,
                        tipoDePaseo,
                        lugarPaseo,
                        tipoEmbarcacion,
                        cantidadDePersonas

                );
            }
            if (tipoServicio == 3) {
                int tipoDeExcursion =0;
                while (tipoDeExcursion < 1 || tipoDeExcursion > 3) {
                    try{
                    System.out.println("Ingrese el tipo de excursion: (\n 1= Treking, 2=Histórica, 3=Acuática)");
                    tipoDeExcursion = sc.nextInt();
                    }catch (Exception e) {
                        System.out.println("Ingrese un valor válido: (\n 1= Treking, 2=Histórica, 3=Acuática)");
                        sc.nextInt();
                    }
                }
                System.out.println("Ingrese nombre de lugar visitado: ");
                String lugarDeVisita = sc.nextLine();
                boolean  lugarHistorico =  false;
                boolean cualidadDelLugar = false;
                while (!cualidadDelLugar){
                    try{
                    System.out.println("¿El lugar visitado es un lugar histórico?: (Escriba 'true' si lo es, de caso contrario escribir 'false') ");
                    lugarHistorico = sc.nextBoolean();
                    sc.nextLine();
                    cualidadDelLugar = true;
                    }catch (Exception e) {
                        System.out.println("Debe ingresar 'true' o 'false'");
                        sc.nextLine();
                    }
                }
                boolean excursionTransporte = false;
                boolean transporteParaExcursion = false;
                while (!excursionTransporte){
                    try {
                        System.out.println("¿La excursión incluye transporte?: (Escriba 'true' si lo tiene, de caso contrario escribir 'false')");
                        excursionTransporte = sc.nextBoolean();
                        sc.nextLine();
                        transporteParaExcursion = true;
                }catch (Exception e)  {
                        System.out.println("Debe ingresar 'true' o 'false'");
                        sc.nextLine();
                }
                boolean excursionComida =  false;
                boolean comidaParaExcursion = false;
                while (!excursionComida){
                        try {
                            System.out.println("¿La excursión incluye comida?: (Escriba 'true' si la tiene, de caso contrario escribir 'false')");
                            excursionComida = sc.nextBoolean();
                            sc.nextLine();
                            comidaParaExcursion = true;
                        }catch (Exception e)  {
                            System.out.println("Debe ingresar 'true' o 'false'");
                            sc.nextLine();
                        }
                    }
                nuevoServicio = new ExcursionCultural(
                        nombreServicio,
                        descripcionServicio,
                        tipoServicio,
                        costoServicio,
                        estadoServicio,
                        idServicio,
                        tipoDeExcursion,
                        lugarDeVisita,
                        lugarHistorico,
                        excursionTransporte,
                        excursionComida
                );

                }
        } else{
            nuevoServicio = new ServicioTuristico(
                    nombreServicio,
                    descripcionServicio,
                    tipoServicio,
                    costoServicio,
                    estadoServicio,
                    idServicio
            );
        }

        servicios.add(nuevoServicio);
        System.out.println("Servicio guardado correctamente \n");
        nuevoServicio.mostrarInformacion();
        return nuevoServicio;
    }

    public List<ServicioTuristico> listarServicios() {
        return servicios;
    }
}