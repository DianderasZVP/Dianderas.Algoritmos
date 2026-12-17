package DAO;

public class OrdenamientoDAO {

    public void mostrarNotas(int[] notas) {
            for (int nota : notas) {
                System.out.print(nota + " ");
            }
            System.out.println();
        }

    public void ordenarAscendente(int[] notas) {
            // Ciclo externo: controla las pasadas
            for (int i = 0; i < notas.length - 1; i++) {
                // Ciclo interno: compara elementos consecutivos
                for (int j = 0; j < notas.length - 1 - i; j++) {
                    if (notas[j] > notas[j + 1]) {
                        int auxiliar = notas[j];
                        notas[j] = notas[j + 1];
                        notas[j + 1] = auxiliar;
                    }
                }
                System.out.println("\nPasada " + (i + 1));
                mostrarNotas(notas);
            }
        }

    public void ordenarDescendente(int[] notas) {
            for (int i = 0; i < notas.length - 1; i++) {
                for (int j = 0; j < notas.length - 1 - i; j++) {
                    if (notas[j] < notas[j + 1]) {
                        int auxiliar = notas[j];
                        notas[j] = notas[j + 1];
                        notas[j + 1] = auxiliar;
                    }
                }
                System.out.println("\nPasada " + (i + 1));
                mostrarNotas(notas);
            }
        }

    public void ordenarOptimizado(int[] notas) {
            for (int i = 0; i < notas.length - 1; i++) {
                boolean intercambio = false;
                for (int j = 0; j < notas.length - 1 - i; j++) {
                    if (notas[j] > notas[j + 1]) {
                        int auxiliar = notas[j];
                        notas[j] = notas[j + 1];
                        notas[j + 1] = auxiliar;
                        intercambio = true;
                    }
                }
                System.out.println("\nPasada " + (i + 1));
                mostrarNotas(notas);
                if (!intercambio) {
                    System.out.println("Sin intercambios en esta pasada: el arreglo ya está ordenado.");
                    break;
                }
            }
        }
}
