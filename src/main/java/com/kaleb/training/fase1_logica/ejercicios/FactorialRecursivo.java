package com.kaleb.training.fase1_logica.ejercicios;

public class FactorialRecursivo {

    // TODO: implementa factorial recursivo
    // caso base: n <= 1 → devuelve 1
    // caso recursivo: n * factorial(n - 1)
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("factorial(5) = " + factorial(5));   // debe dar 120
        System.out.println("factorial(1) = " + factorial(1));   // debe dar 1
        System.out.println("factorial(0) = " + factorial(0));   // debe dar 1
    }
}
