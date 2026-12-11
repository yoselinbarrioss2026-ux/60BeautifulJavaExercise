/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maintiempo;

/**
 *
 * @author User
 */
public class MainTiempo {
    public static void main(String[] args) {
        Tiempo t1 = new Tiempo(23, 59, 58);
        System.out.println("t1: " + t1);
        t1.avanzarSegundo();
        System.out.println("Avanzar 1 seg: " + t1);
        t1.avanzarSegundo();
        System.out.println("Avanzar otro (debe ser 00:00:00): " + t1);
        System.out.println("--------------------");

        Tiempo t2 = new Tiempo(9, 5, 30);
        System.out.println("t2: " + t2);
        t2.avanzarSegundo();
        System.out.println("Avanzar 1 seg: " + t2);
        System.out.println("Total en segundos: " + t2.aSegundos());
        System.out.println("--------------------");

        // Prueba de validacion
        try {
            Tiempo malo = new Tiempo(25, 70, 90);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Tiempo {
    private int hora;
    private int minuto;
    private int segundo;

    public Tiempo(int hora, int minuto, int segundo) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("Hora invalida: debe ser 0 a 23");
        }
        if (minuto < 0 || minuto > 59) {
            throw new IllegalArgumentException("Minuto invalido: debe ser 0 a 59");
        }
        if (segundo < 0 || segundo > 59) {
            throw new IllegalArgumentException("Segundo invalido: debe ser 0 a 59");
        }
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }

    public void avanzarSegundo() {
        segundo++;
        if (segundo > 59) {
            segundo = 0;
            minuto++;
            if (minuto > 59) {
                minuto = 0;
                hora++;
                if (hora > 23) {
                    hora = 0;
                }
            }
        }
    }

    public void retrocederSegundo() {
        segundo--;
        if (segundo < 0) {
            segundo = 59;
            minuto--;
            if (minuto < 0) {
                minuto = 59;
                hora--;
                if (hora < 0) {
                    hora = 23;
                }
            }
        }
    }

    public int aSegundos() {
        return hora * 3600 + minuto * 60 + segundo;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}