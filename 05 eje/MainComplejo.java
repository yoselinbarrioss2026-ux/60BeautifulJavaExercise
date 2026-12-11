/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maincomplejo;

/**
 *
 * @author User
 */
public class MainComplejo {
    
    public static void main(String[] args) {
        NumeroComplejo n1 = new NumeroComplejo(3, 4);
        NumeroComplejo n2 = new NumeroComplejo(1, 2);

        System.out.println("n1 = " + n1);
        System.out.println("n2 = " + n2);

        System.out.println("Suma: " + n1.sumar(n2));
        System.out.println("Resta: " + n1.restar(n2));
        System.out.println("Multiplicacion: " + n1.multiplicar(n2));
        System.out.println("Modulo de n1: " + n1.calcularModulo());

        // Prueba de inmutabilidad: n1 no debe cambiar
        System.out.println("n1 despues de operar (debe seguir siendo 3 + 4i): " + n1);

        // Prueba de los otros constructores
        NumeroComplejo n3 = new NumeroComplejo(5);
        NumeroComplejo n4 = new NumeroComplejo();
        System.out.println("n3 = " + n3);
        System.out.println("n4 = " + n4);
    }
}

class NumeroComplejo {
    private double real;
    private double imaginario;

    // Constructor 1: completo
    public NumeroComplejo(double real, double imaginario) {
        this.real = real;
        this.imaginario = imaginario;
    }

    // Constructor 2: solo real, imaginario = 0
    public NumeroComplejo(double real) {
        this(real, 0);
    }

    // Constructor 3: vacio, 0 + 0i
    public NumeroComplejo() {
        this(0, 0);
    }

    public double getReal() { return real; }
    public double getImaginario() { return imaginario; }

    // Retorna NUEVO objeto, no cambia este
    public NumeroComplejo sumar(NumeroComplejo otro) {
        return new NumeroComplejo(this.real + otro.real, this.imaginario + otro.imaginario);
    }

    public NumeroComplejo restar(NumeroComplejo otro) {
        return new NumeroComplejo(this.real - otro.real, this.imaginario - otro.imaginario);
    }

    public NumeroComplejo multiplicar(NumeroComplejo otro) {
        // (a+bi)*(c+di) = (ac - bd) + (ad + bc)i
        double nuevoReal = this.real * otro.real - this.imaginario * otro.imaginario;
        double nuevoImaginario = this.real * otro.imaginario + this.imaginario * otro.real;
        return new NumeroComplejo(nuevoReal, nuevoImaginario);
    }

    public double calcularModulo() {
        return Math.sqrt(real * real + imaginario * imaginario);
    }

    @Override
    public String toString() {
        if (imaginario >= 0) {
            return real + " + " + imaginario + "i";
        } else {
            return real + " - " + (-imaginario) + "i";
        }
    }
} 