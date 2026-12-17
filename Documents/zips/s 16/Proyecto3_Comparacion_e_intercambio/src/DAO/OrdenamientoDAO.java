package DAO;

public class OrdenamientoDAO {

    public void mostrarNotas(int[] notas) {
            for (int nota : notas) {
                System.out.print(nota + " ");
            }
            System.out.println();
        }

    public void compararPrimeraConSegunda(int[] notas) {
            if (notas.length < 2) {
                throw new IllegalArgumentException("Se necesitan al menos 2 calificaciones.");
            }
            if (notas[0] > notas[1]) {
                System.out.println("La primera calificación (" + notas[0]
                        + ") es mayor que la segunda (" + notas[1] + ").");
                int auxiliar = notas[0];
                notas[0] = notas[1];
                notas[1] = auxiliar;
                System.out.println("Se intercambiaron las posiciones 0 y 1.");
            } else {
                System.out.println("La primera calificación (" + notas[0]
                        + ") no es mayor que la segunda (" + notas[1] + ").");
            }
        }

    public void intercambiar(int[] notas, int posicion1, int posicion2) {
            if (posicion1 < 0 || posicion1 >= notas.length
                    || posicion2 < 0 || posicion2 >= notas.length) {
                throw new IndexOutOfBoundsException("Posición fuera de rango.");
            }
            int auxiliar = notas[posicion1];
            notas[posicion1] = notas[posicion2];
            notas[posicion2] = auxiliar;
        }
}
