package com.kaleb.training.fase1_logica.ejercicios;

public class ExcepcionesDemo {

    public static void main(String[] args) {
        // ===== Caso 1: excepción atrapada =====
        try {
            System.out.print("1 ");
            int x = 10 / 0;            // ArithmeticException
            System.out.print("2 ");
        } catch (ArithmeticException e) {
            System.out.print("3 ");
        } finally {
            System.out.print("4 ");
        }
        System.out.println();

        // ===== Caso 2: SIN excepción =====
        try {
            System.out.print("5 ");
            int y = 10 / 2;            // no falla
            System.out.print("6 ");
        } catch (ArithmeticException e) {
            System.out.print("7 ");
        } finally {
            System.out.print("8 ");
        }
        System.out.println();

        // ===== Caso 3: unchecked — NumberFormatException =====
        try {
            int num = Integer.parseInt("abc");   // "abc" no es número
            System.out.println("9 " + num);
        } catch (NumberFormatException e) {
            System.out.println("10 No se pudo convertir");
        } finally {
            System.out.println("11 fin");
        }
    }
}
