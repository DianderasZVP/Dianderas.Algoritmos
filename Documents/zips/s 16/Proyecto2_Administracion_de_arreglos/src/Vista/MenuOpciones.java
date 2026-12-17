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
            System.out.println("      PROYECTO 2: ADMINISTRACIÓN Y MODIFICACIÓN DE NOTAS");
            System.out.println("===================================================");
            System.out.println("1. Registro y recorrido de arreglos mediante índices");
            System.out.println("2. Sistema de administración y modificación de notas");
            System.out.println("3. Búsqueda del mayor y menor valor en un arreglo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
                switch (opcion) {
                    case 1: controlador.registroRecorridoIndices(); break;
                    case 2: controlador.sistemaNotas(); break;
                    case 3: controlador.buscarMayorMenor(); break;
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
