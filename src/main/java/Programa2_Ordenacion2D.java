 import java.util.Arrays; // Importa Arrays.sort()

public class Programa2_Ordenacion2D {

    // Matriz 3x3 de enteros
    private static int[][] matriz = {
        {60, 20, 40},
        {10, 90, 30},
        {50, 70, 80}
    };

    /**
     * Método que ordena una fila específica usando Arrays.sort()
     */
    public static void ordenarFila(int fila) {
        Arrays.sort(matriz[fila]); // Ordena la fila directamente
    }

    /**
     * Muestra la matriz en consola
     */
    public static void mostrarMatriz(String mensaje) {
        System.out.println(mensaje);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto de línea después de cada fila
        }
        System.out.println(); // Espacio entre matrices
    }

    // Método principal
    public static void main(String[] args) {
        // Mostrar matriz original
        mostrarMatriz("Matriz original:");

        // Ordenar la fila 1 (segunda fila, índice 1)
        ordenarFila(1);

        // Mostrar matriz con fila ordenada
        mostrarMatriz("Matriz con fila 1 ordenada:");
    }
}