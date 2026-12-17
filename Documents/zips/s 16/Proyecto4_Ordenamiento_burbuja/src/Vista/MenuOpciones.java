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
            System.out.println("      PROYECTO 4: ORDENAMIENTO BURBUJA");
            System.out.println("===================================================");
            System.out.println("1. Sistema de ordenamiento ascendente y descendente - Ascendente");
            System.out.println("2. Sistema de ordenamiento ascendente y descendente - Descendente");
            System.out.println("3. Ordenamiento burbuja optimizado (Bubble Sort)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
                switch (opcion) {
                    case 1: controlador.ordenarAscendente(); break;
                    case 2: controlador.ordenarDescendente(); break;
                    case 3: controlador.ordenarOptimizado(); break;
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
