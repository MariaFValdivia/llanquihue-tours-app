package cl.llanquihuetours.main;

import cl.llanquihuetours.data.GestorEntidades;
import cl.llanquihuetours.data.ServicioTuristico;
import cl.llanquihuetours.model.GestionServicios;
import cl.llanquihuetours.ui.VentanaPrincipal; // <-- Faltaba esta línea
import java.util.List;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });

        GestionServicios gestion = new GestionServicios();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n=== LLANQUIHUE TOURS ===");
            System.out.println("1. Crear nuevo servicio turístico");
            System.out.println("2. Listar servicios registrados");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        gestion.crearServicio();
                        break;
                    case 2:
                        List<ServicioTuristico> lista = gestion.listarServicios();
                        if (lista.isEmpty()) {
                            System.out.println("\nNo hay servicios registrados aún.");
                        } else {
                            System.out.println("\n--- LISTA DE SERVICIOS ---");
                            for (ServicioTuristico s : lista) {
                                s.mostrarInformacion();
                                System.out.println("--------------------------");
                            }
                        }
                        break;
                    case 3:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intenta con 1, 2 o 3.");
                }
            } catch (Exception e) {
                System.out.println("Error: Por favor ingresa un número válido.");
                sc.nextLine();
            }

        } while (opcion != 3);

        sc.close();
    }
}