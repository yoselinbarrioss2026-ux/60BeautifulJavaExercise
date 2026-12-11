/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainfecha;

/**
 *
 * @author User
 */
public class MainFecha {
    public static void main(String[] args) {
        Fecha f1 = new Fecha(28, 2, 2024);
        System.out.println("f1: " + f1);
        System.out.println("Es bisiesto 2024? " + f1.esBisiesto());
        f1.avanzarDia();
        System.out.println("Avanzar 1 dia (debe ser 29/02): " + f1);
        f1.avanzarDia();
        System.out.println("Avanzar otro (debe ser 01/03): " + f1);
        System.out.println("--------------------");

        Fecha f2 = new Fecha(31, 12, 2025);
        System.out.println("f2: " + f2);
        f2.avanzarDia();
        System.out.println("Avanzar (debe ser 01/01/2026): " + f2);
        f2.retrocederDia();
        System.out.println("Retroceder (debe volver a 31/12/2025): " + f2);
        System.out.println("--------------------");

        // Pruebas de validacion
        try {
            Fecha mala = new Fecha(30, 2, 2025);
            System.out.println("Esto no debe salir: " + mala);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }

        try {
            Fecha mala2 = new Fecha(32, 13, 2025);
            System.out.println("Esto no debe salir: " + mala2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        if (anio < 1) {
            throw new IllegalArgumentException("Anio invalido");
        }
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mes invalido: debe ser 1 a 12");
        }
        if (dia < 1 || dia > diasEnMes(mes, anio)) {
            throw new IllegalArgumentException("Dia invalido para ese mes/anio");
        }
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }

    public boolean esBisiesto() {
        return esBisiesto(anio);
    }

    public static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    }

    private static int diasEnMes(int mes, int anio) {
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return esBisiesto(anio) ? 29 : 28;
            default:
                return 0;
        }
    }

    public void avanzarDia() {
        dia++;
        if (dia > diasEnMes(mes, anio)) {
            dia = 1;
            mes++;
            if (mes > 12) {
                mes = 1;
                anio++;
            }
        }
    }

    public void retrocederDia() {
        dia--;
        if (dia < 1) {
            mes--;
            if (mes < 1) {
                mes = 12;
                anio--;
            }
            dia = diasEnMes(mes, anio);
        }
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }
}