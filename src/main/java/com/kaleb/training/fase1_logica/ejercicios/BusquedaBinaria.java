package com.kaleb.training.fase1_logica.ejercicios;

public class BusquedaBinaria {

    // Busca "objetivo" en un arreglo ORDENADO y devuelve su índice (o -1 si no está)
    public static int busquedaBinaria(int[] arreglo, int objetivo) {
        int izquierda = 0;
        int derecha = arreglo.length - 1;

        while (izquierda <= derecha) {
            int medio = (izquierda + derecha) / 2;
            if (arreglo[medio] == objetivo) {
                return medio; // lo encontró
            } else if (arreglo[medio] < objetivo) {
                izquierda = medio + 1; // busca en la derecha
            } else {
                derecha = medio - 1; // busca en la izquierda
            }

            // TODO: compara arreglo[medio] con objetivo
            // - si son iguales → devuelve medio (lo encontraste)
            // - si objetivo es mayor → busca en la derecha (izquierda = medio + 1)
            // - si objetivo es menor → busca en la izquierda (derecha = medio - 1)
        }

        return -1; // no lo encontró
    }

    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 12, 16, 23, 38, 45, 56};

        System.out.println("Índice de 23: " + busquedaBinaria(numeros, 23));  // debe dar 5
        System.out.println("Índice de 2: " + busquedaBinaria(numeros, 2));    // debe dar 0
        System.out.println("Índice de 56: " + busquedaBinaria(numeros, 56));  // debe dar 8
        System.out.println("Índice de 99: " + busquedaBinaria(numeros, 99));  // debe dar -1
    }
}
