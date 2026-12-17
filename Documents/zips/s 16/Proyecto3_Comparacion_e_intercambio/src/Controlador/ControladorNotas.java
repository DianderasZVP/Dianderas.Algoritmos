package Controlador;

import DAO.OrdenamientoDAO;

public class ControladorNotas {

    private final OrdenamientoDAO dao;

    public ControladorNotas(OrdenamientoDAO dao) {
        this.dao = dao;
    }

    // Comparación e intercambio de dos calificaciones
    public void comparacionDosCalificaciones() {
            int[] notas = {17, 10, 15, 8, 19};
            System.out.println("NOTAS ORIGINALES");
            dao.mostrarNotas(notas);
            dao.compararPrimeraConSegunda(notas);
            System.out.println("Después de comparar:");
            dao.mostrarNotas(notas);
        }

    // Intercambio de elementos mediante un método reutilizable
    public void intercambioMetodo() {
            int[] notas = {17, 10, 15, 8, 19};
            System.out.println("NOTAS ORIGINALES");
            dao.mostrarNotas(notas);
            dao.intercambiar(notas, 2, 3);
            System.out.println("Después de intercambiar las posiciones 2 y 3:");
            dao.mostrarNotas(notas);
        }

    // Sistema de comparación e intercambio de calificaciones
    public void sistemaComparacionIntercambio() {
            int[] notas = {17, 10, 15, 8, 19};
            System.out.println("NOTAS ORIGINALES");
            dao.mostrarNotas(notas);
            dao.compararPrimeraConSegunda(notas);
            System.out.println("Después de comparar:");
            dao.mostrarNotas(notas);
            dao.intercambiar(notas, 2, 3);
            System.out.println("Después de intercambiar las posiciones 2 y 3:");
            dao.mostrarNotas(notas);
        }
}
