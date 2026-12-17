package Vista;

import Controlador.ControladorNotas;
import java.util.Scanner;

public class MenuOpciones {
    private final ControladorNotas controlador;
    private final Scanner teclado = new Scanner(System.in);

    public MenuOpciones(ControladorNotas controlador) {
        this.controlador = controlador;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===================================================");
            System.out.println("      PROYECTO 3: COMPARACIÓN E INTERCAMBIO");
            System.out.println("===================================================");
            System.out.println("1. Comparación e intercambio de dos calificaciones");
            System.out.println("2. Intercambio de elementos mediante un método reutilizable");
            System.out.println("3. Sistema de comparación e intercambio de calificaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
                switch (opcion) {
                    case 1: controlador.comparacionDosCalificaciones(); break;
                    case 2: controlador.intercambioMetodo(); break;
                    case 3: controlador.sistemaComparacionIntercambio(); break;
                    case 0: break;
                    default: System.out.println("Opción incorrecta.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                opcion = -1;
            } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
                opcion = -1;
            }
        } while (opcion != 0);
        System.out.println("Gracias por utilizar el sistema.");
    }
}
