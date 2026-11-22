package com.kaleb.training.fase1_logica.ejercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class OrdenarPersonas {

    static class Persona implements Comparable<Persona> {
        String nombre;
        int edad;

        Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }

        // Comparable: orden natural por NOMBRE
        @Override
        public int compareTo(Persona otra) {
            // TODO: compara this.nombre con otra.nombre usando compareTo de String
            return this.nombre.compareTo(otra.nombre);
        }

        @Override
        public String toString() {
            return nombre + " (" + edad + ")";
        }
    }

    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Kaleb", 25));
        personas.add(new Persona("Ana", 30));
        personas.add(new Persona("Luis", 22));
        personas.add(new Persona("Maria", 28));

        // TODO 1: ordena por nombre (natural) con Collections.sort(personas) e imprime
        Collections.sort(personas);
        System.out.println(personas);
        // TODO 2: ordena por edad con un Comparator (lambda) e imprime
        // Comparator<Persona> porEdad = (a, b) -> Integer.compare(a.edad, b.edad);
        // Collections.sort(personas, porEdad);
        Collections.sort(personas, Comparator.comparingInt(p -> p.edad));
        System.out.println(personas);

        // TODO 3: ordena por edad DESCENDENTE con un Comparator e imprime
        Comparator<Persona> porEdadDesc = (a, b) -> Integer.compare(b.edad, a.edad);
        Collections.sort(personas, porEdadDesc);
        System.out.println(personas);
    }
}
