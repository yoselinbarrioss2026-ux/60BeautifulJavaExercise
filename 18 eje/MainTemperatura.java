/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maintemperatura;

/**
 *
 * @author User
 */
public class MainTemperatura {
    public static void main(String[] args) {
        Temperatura t1 = new Temperatura(25, 'C');
        System.out.println("t1: " + t1);
        System.out.println("t1 en F: " + t1.convertirA('F'));
        System.out.println("--------------------");

        Temperatura t2 = new Temperatura(77, 'F');
        System.out.println("t2: " + t2);
        System.out.println("t2 en C: " + t2.convertirA('C'));
        System.out.println("--------------------");

        Temperatura t3 = new Temperatura(0, 'C');
        System.out.println("t3: " + t3 + " (agua congelada)");
        System.out.println("t3 en F: " + t3.convertirA('F'));

        // Prueba de validacion
        try {
            Temperatura mala = new Temperatura(-300, 'C');
            System.out.println("Esto no debe salir: " + mala);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Temperatura {
    private double grados;
    private char escala; // 'C' o 'F'

    public Temperatura(double grados, char escala) {
        escala = Character.toUpperCase(escala);
        if (escala != 'C' && escala != 'F') {
            throw new IllegalArgumentException("Escala debe ser C o F");
        }
        // Validar cero absoluto
        if (escala == 'C' && grados < -273.15) {
            throw new IllegalArgumentException("Temperatura abajo del cero absoluto en C");
        }
        if (escala == 'F' && grados < -459.67) {
            throw new IllegalArgumentException("Temperatura abajo del cero absoluto en F");
        }
        this.grados = grados;
        this.escala = escala;
    }

    public double getGrados() { return grados; }
    public char getEscala() { return escala; }

    // Convierte a la otra escala, sin cambiar el original
    public Temperatura convertirA(char nuevaEscala) {
        nuevaEscala = Character.toUpperCase(nuevaEscala);
        if (nuevaEscala == escala) {
            return new Temperatura(grados, escala);
        }
        if (escala == 'C' && nuevaEscala == 'F') {
            return new Temperatura(grados * 9.0 / 5.0 + 32, 'F');
        } else {
            return new Temperatura((grados - 32) * 5.0 / 9.0, 'C');
        }
    }

    public boolean esCongelacion() {
        if (escala == 'C') return grados <= 0;
        else return grados <= 32;
    }

    @Override
    public String toString() {
        return grados + " " + escala;
    }
}