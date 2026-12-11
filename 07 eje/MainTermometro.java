/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maintermometro;

/**
 *
 * @author User
 */
public class MainTermometro {

    public static void main(String[] args) {
        Termometro t1 = new Termometro(25, 'C');
        System.out.println("t1: " + t1);
        System.out.println("t1 en F: " + t1.convertirA('F'));
        System.out.println("t1 en K: " + t1.convertirA('K'));

        Termometro t2 = new Termometro(77, 'F');
        System.out.println("t2: " + t2);
        System.out.println("t2 en C: " + t2.convertirA('C'));

        // Prueba de validacion: abajo del cero absoluto no debe dejar
        Termometro t3 = new Termometro(-300, 'C');
        System.out.println("t3 con -300C (invalido): " + t3);

        t1.setTemperatura(-500, 'C');
        System.out.println("t1 despues de intentar -500C: " + t1);
    }
}

class Termometro {
    private double temperatura;
    private char escala; // 'C', 'F', 'K'

    public Termometro(double temperatura, char escala) {
        escala = Character.toUpperCase(escala);
        if (escala != 'C' && escala != 'F' && escala != 'K') {
            throw new IllegalArgumentException("Escala debe ser C, F o K");
        }
        this.escala = escala;
        setTemperatura(temperatura, escala);
    }

    public double getTemperatura() { return temperatura; }
    public char getEscala() { return escala; }

    public void setTemperatura(double temperatura, char escala) {
        escala = Character.toUpperCase(escala);
        boolean esValida = true;
        if (escala == 'C' && temperatura < -273.15) esValida = false;
        if (escala == 'F' && temperatura < -459.67) esValida = false;
        if (escala == 'K' && temperatura < 0) esValida = false;

        if (!esValida) {
            System.out.println("Temperatura invalida: abajo del cero absoluto. No se cambio.");
            return;
        }
        this.temperatura = temperatura;
        this.escala = escala;
    }

    // Convierte este termometro a otra escala, sin cambiar el original
    public Termometro convertirA(char nuevaEscala) {
        nuevaEscala = Character.toUpperCase(nuevaEscala);
        // Primero pasar todo a Celsius
        double enCelsius = temperatura;
        if (escala == 'F') {
            enCelsius = (temperatura - 32) * 5.0 / 9.0;
        } else if (escala == 'K') {
            enCelsius = temperatura - 273.15;
        }

        if (nuevaEscala == 'C') {
            return new Termometro(enCelsius, 'C');
        } else if (nuevaEscala == 'F') {
            return new Termometro(enCelsius * 9.0 / 5.0 + 32, 'F');
        } else {
            return new Termometro(enCelsius + 273.15, 'K');
        }
    }

    @Override
    public String toString() {
        return temperatura + " " + escala;
    }
}