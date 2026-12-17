package DAO;

public class OrdenamientoDAO {

    public void mostrarNotas(int[] notas) {
            for (int nota : notas) {
                System.out.print(nota + " ");
            }
            System.out.println();
        }

    public void mostrarCantidad(int[] notas) {
            System.out.println("Cantidad de estudiantes: " + notas.length);
        }

    public void recorrerNotas(int[] notas) {
            for (int i = 0; i < notas.length; i++) {
                System.out.println("Posición " + i + ": " + notas[i]);
            }
        }

    public void modificarNota(int[] notas, int posicion, int nuevaNota) {
            if (posicion < 0 || posicion >= notas.length) {
                throw new IndexOutOfBoundsException("Posición fuera de rango.");
            }
            notas[posicion] = nuevaNota;
        }

    public int hallarMayor(int[] notas) {
            int mayor = notas[0];
            for (int i = 1; i < notas.length; i++) {
                if (notas[i] > mayor) {
                    mayor = notas[i];
                }
            }
            return mayor;
        }

    public int hallarMenor(int[] notas) {
            int menor = notas[0];
            for (int i = 1; i < notas.length; i++) {
                if (notas[i] < menor) {
                    menor = notas[i];
                }
            }
            return menor;
        }
}
