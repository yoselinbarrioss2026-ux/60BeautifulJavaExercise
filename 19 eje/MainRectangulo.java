/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainrectangulo;

/**
 *
 * @author User
 */
public class MainRectangulo {
    public static void main(String[] args) {
        Rectangulo r1 = new Rectangulo(5, 3);
        System.out.println(r1);
        System.out.println("Area: " + r1.calcularArea());
        System.out.println("Perimetro: " + r1.calcularPerimetro());
        System.out.println("Es cuadrado? " + r1.esCuadrado());
        System.out.println("--------------------");

        Rectangulo r2 = new Rectangulo(4, 4);
        System.out.println(r2);
        System.out.println("Area: " + r2.calcularArea());
        System.out.println("Es cuadrado? " + r2.esCuadrado());
        System.out.println("--------------------");

        // Prueba de validacion
        try {
            Rectangulo malo = new Rectangulo(-2, 5);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Base y altura deben ser mayores a cero");
        }
        this.base = base;
        this.altura = altura;
    }

    public double getBase() { return base; }
    public double getAltura() { return altura; }

    public double calcularArea() {
        return base * altura;
    }

    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    public boolean esCuadrado() {
        return base == altura;
    }

    @Override
    public String toString() {
        return "Rectangulo: base = " + base + ", altura = " + altura;
    }
}