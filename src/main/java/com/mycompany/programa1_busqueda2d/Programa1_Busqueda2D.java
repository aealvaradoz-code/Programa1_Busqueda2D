package com.mycompany.programa1_busqueda2d;
public class Programa1_Busqueda2D {
    // Matriz 3x3 de enteros con valores y ejemplo
    private static int[][] matriz = {
        {10, 20, 30},
        {40, 50, 60},
        {70, 80, 90}
    };

    /**
     * Método que busca un valor en la matriz y devuelve su posición [fila, columna]
     * Si no se encuentra, devuelve [-1, -1]
     */
    public static int[] buscarValor(int valor) {
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                if (matriz[fila][columna] == valor) {
                    return new int[]{fila, columna};
                }
            }
        }
        return new int[]{-1, -1}; // No encontrado
    }

    // Método principal
    public static void main(String[] args) {
        int valorABuscar = 50; // Puedes cambiar este valor para probar

        int[] posicion = buscarValor(valorABuscar);

        if (posicion[0] == -1 && posicion[1] == -1) {
            System.out.println("El valor " + valorABuscar + " no se encontró en la matriz.");
        } else {
            System.out.println("El valor " + valorABuscar + " se encontró en la posición [" 
                    + posicion[0] + "," + posicion[1] + "]");
        }
    }
}
