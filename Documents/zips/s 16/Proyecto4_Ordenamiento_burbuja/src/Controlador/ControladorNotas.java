package Controlador;

import DAO.OrdenamientoDAO;

public class ControladorNotas {

    private final OrdenamientoDAO dao;

    public ControladorNotas(OrdenamientoDAO dao) {
        this.dao = dao;
    }

    // Sistema de ordenamiento ascendente y descendente - Ascendente
    public void ordenarAscendente() {
            int[] notas = {14, 18, 11, 20, 9, 16, 13, 15, 8, 19};
            System.out.println("ARREGLO ORIGINAL");
            dao.mostrarNotas(notas);
            dao.ordenarAscendente(notas);
            System.out.println("\nARREGLO ORDENADO (ASCENDENTE)");
            dao.mostrarNotas(notas);
        }

    // Sistema de ordenamiento ascendente y descendente - Descendente
    public void ordenarDescendente() {
            int[] notas = {14, 18, 11, 20, 9, 16, 13, 15, 8, 19};
            System.out.println("ARREGLO ORIGINAL");
            dao.mostrarNotas(notas);
            dao.ordenarDescendente(notas);
            System.out.println("\nARREGLO ORDENADO (DESCENDENTE)");
            dao.mostrarNotas(notas);
        }

    // Ordenamiento burbuja optimizado (Bubble Sort)
    public void ordenarOptimizado() {
            int[] notas = {14, 18, 11, 20, 9, 16, 13, 15, 8, 19};
            System.out.println("ARREGLO ORIGINAL");
            dao.mostrarNotas(notas);
            dao.ordenarOptimizado(notas);
            System.out.println("\nARREGLO ORDENADO (OPTIMIZADO)");
            dao.mostrarNotas(notas);
        }
}
