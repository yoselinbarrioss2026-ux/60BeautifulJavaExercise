/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maintriangulo;

/**
 *
 * @author User
 */
public class MainTriangulo {
    public static void main(String[] args) {
        Triangulo t1 = new Triangulo(3, 4, 5);
        System.out.println("t1: " + t1);
        System.out.println("Perimetro: " + t1.calcularPerimetro());
        System.out.println("Area: " + t1.calcularArea());
        System.out.println("Tipo: " + t1.obtenerTipo());
        System.out.println("--------------------");

        Triangulo t2 = new Triangulo(5, 5, 5);
        System.out.println("t2: " + t2);
        System.out.println("Perimetro: " + t2.calcularPerimetro());
        System.out.println("Area: " + t2.calcularArea());
        System.out.println("Tipo: " + t2.obtenerTipo());
        System.out.println("--------------------");

        Triangulo t3 = new Triangulo(5, 5, 8);
        System.out.println("t3: " + t3);
        System.out.println("Tipo: " + t3.obtenerTipo());
        System.out.println("--------------------");

        // Prueba de validacion: triangulo imposible
        try {
            Triangulo tMal = new Triangulo(1, 2, 10);
            System.out.println("Esto no deberia salir: " + tMal);
        } catch (IllegalArgumentException e) {
            System.out.println("Error atrapado bien: " + e.getMessage());
        }
    }
}

class Triangulo {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double lado1, double lado2, double lado3) {
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            throw new IllegalArgumentException("Los lados deben ser positivos");
        }
        // Regla del triangulo: cada lado < suma de los otros dos
        if (lado1 >= lado2 + lado3 || lado2 >= lado1 + lado3 || lado3 >= lado1 + lado2) {
            throw new IllegalArgumentException("No es un triangulo valido: un lado es mayor o igual a la suma de los otros dos");
        }
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double getLado1() { return lado1; }
    public double getLado2() { return lado2; }
    public double getLado3() { return lado3; }

    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    public double calcularArea() {
        // Formula de Heron
        double s = calcularPerimetro() / 2.0;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    public String obtenerTipo() {
        if (lado1 == lado2 && lado2 == lado3) {
            return "Equilatero";
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            return "Isosceles";
        } else {
            return "Escaleno";
        }
    }

    @Override
    public String toString() {
        return "Triangulo: " + lado1 + ", " + lado2 + ", " + lado3;
    }
}