/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maincirculo;

/**
 *
 * @author User
 */
public class MainCirculo {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(5);
        System.out.println(c1);
        System.out.println("Area: " + c1.calcularArea());
        System.out.println("Perimetro: " + c1.calcularPerimetro());
        System.out.println("--------------------");

        Circulo c2 = new Circulo(2.5);
        System.out.println(c2);
        System.out.println("Area: " + c2.calcularArea());
        System.out.println("Diametro: " + c2.calcularDiametro());
        System.out.println("--------------------");

        // Prueba de validacion
        try {
            Circulo malo = new Circulo(-3);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Circulo {
    private double radio;

    public Circulo(double radio) {
        if (radio <= 0) {
            throw new IllegalArgumentException("Radio debe ser mayor a cero");
        }
        this.radio = radio;
    }

    public double getRadio() { return radio; }

    public void setRadio(double radio) {
        if (radio <= 0) {
            System.out.println("Radio invalido: debe ser mayor a cero. No se cambio.");
            return;
        }
        this.radio = radio;
    }

    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    public double calcularDiametro() {
        return radio * 2;
    }

    @Override
    public String toString() {
        return "Circulo: radio = " + radio;
    }
}