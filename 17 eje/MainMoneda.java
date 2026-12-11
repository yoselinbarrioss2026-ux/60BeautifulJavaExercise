/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainmoneda;

/**
 *
 * @author User
 */
public class MainMoneda {
    public static void main(String[] args) {
        Moneda m1 = new Moneda(400000, "COP");
        System.out.println("m1: " + m1);
        System.out.println("m1 en USD: " + m1.convertirA("USD"));
        System.out.println("m1 en EUR: " + m1.convertirA("EUR"));
        System.out.println("--------------------");

        Moneda m2 = new Moneda(100, "USD");
        System.out.println("m2: " + m2);
        System.out.println("m2 en COP: " + m2.convertirA("COP"));
        System.out.println("m2 en EUR: " + m2.convertirA("EUR"));
        System.out.println("--------------------");

        // Prueba de validacion
        try {
            Moneda mala = new Moneda(-50, "USD");
            System.out.println("Esto no debe salir: " + mala);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Moneda {
    private double valor;
    private String tipo; // COP, USD, EUR

    // Tasas: cuanto vale 1 USD en cada moneda
    private static final double COP_POR_USD = 4000;
    private static final double EUR_POR_USD = 0.92;

    public Moneda(double valor, String tipo) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor no puede ser negativo");
        }
        tipo = tipo.toUpperCase();
        if (!tipo.equals("COP") && !tipo.equals("USD") && !tipo.equals("EUR")) {
            throw new IllegalArgumentException("Tipo debe ser COP, USD o EUR");
        }
        this.valor = valor;
        this.tipo = tipo;
    }

    public double getValor() { return valor; }
    public String getTipo() { return tipo; }

    // Primero pasa todo a USD y luego a la moneda que piden
    public Moneda convertirA(String nuevoTipo) {
        nuevoTipo = nuevoTipo.toUpperCase();

        double enUSD = valor;
        if (tipo.equals("COP")) {
            enUSD = valor / COP_POR_USD;
        } else if (tipo.equals("EUR")) {
            enUSD = valor / EUR_POR_USD;
        }

        double nuevoValor = enUSD;
        if (nuevoTipo.equals("COP")) {
            nuevoValor = enUSD * COP_POR_USD;
        } else if (nuevoTipo.equals("EUR")) {
            nuevoValor = enUSD * EUR_POR_USD;
        }

        return new Moneda(nuevoValor, nuevoTipo);
    }

    @Override
    public String toString() {
        return valor + " " + tipo;
    }
}