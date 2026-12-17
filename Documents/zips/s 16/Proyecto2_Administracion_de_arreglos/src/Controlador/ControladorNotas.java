package Controlador;

import DAO.OrdenamientoDAO;

public class ControladorNotas {

    private final OrdenamientoDAO dao;

    public ControladorNotas(OrdenamientoDAO dao) {
        this.dao = dao;
    }

    // Registro y recorrido de arreglos mediante índices
    public void registroRecorridoIndices() {
            int[] numeros = new int[5];
            numeros[0] = 15;
            numeros[1] = 8;
            numeros[2] = 19;
            numeros[3] = 11;
            numeros[4] = 13;
            dao.mostrarCantidad(numeros);
            dao.recorrerNotas(numeros);
        }

    // Sistema de administración y modificación de notas
    public void sistemaNotas() {
            int[] notas = {12, 16, 9, 18, 14};
            System.out.println("NOTAS ORIGINALES");
            dao.recorrerNotas(notas);
            dao.mostrarCantidad(notas);
            // El tercer estudiante está en el índice 2
            dao.modificarNota(notas, 2, 15);
            System.out.println("\nNOTAS DESPUÉS DE MODIFICAR AL TERCER ESTUDIANTE");
            dao.recorrerNotas(notas);
        }

    // Búsqueda del mayor y menor valor en un arreglo
    public void buscarMayorMenor() {
            int[] notas = {14, 18, 11, 20, 15};
            System.out.println("NOTAS REGISTRADAS");
            dao.mostrarNotas(notas);
            System.out.println("Calificación más alta: " + dao.hallarMayor(notas));
            System.out.println("Calificación más baja: " + dao.hallarMenor(notas));
        }
}
