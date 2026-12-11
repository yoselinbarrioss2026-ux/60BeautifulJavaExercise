/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicios;

/**
 *
 * @author User
 */
public class Estudiante {
   
    private String codigo;
    private String nombre;
    private String carrera;
    private double[] notas = new double[4];


    // Constructor 1 - sin notas
    public Estudiante (String codigo, String nombre, String carrera) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    // Constructor 2 - con notas
    public Estudiante (String codigo, String nombre, String carrera, double[] notasIniciales) {
        this(codigo, nombre, carrera);
        for (int i = 0; i < 4 && i < notasIniciales.length; i++) {
            asignarNota(i, notasIniciales[i]);
        }
    }

    // Validacion de notas
    public void asignarNota(int posicion, double nota) {
        if (posicion < 0 || posicion >= 4) {
            System.out.println("Posicion invalida");
            return;
        }
        if (nota < 0 || nota > 5.0) {
            System.out.println("Nota " + nota + " rechazada, debe ser entre 0 y 5");
            return;
        }
        setNota(posicion, nota); 
    }

    // SET y GET para las notas
    public void setNota(int posicion, double nota) {
        this.notas[posicion] = nota;
    }

    public double getNota(int posicion) {
        return this.notas[posicion];
    }

    // Promedio - ignora las notas en 0
    public double calcularPromedio() {
        double suma = 0;
        int cont = 0;
        for (double n : notas) {
            if (n > 0) {
                suma += n;
                cont++;
            }
        }
        if (cont == 0) {
            return 0;
        }
        return suma / cont;
    }

    
    public String obtenerEstado() {
        double prom = calcularPromedio();
        if (prom >= 4.0) {
            return "Promocion";
        } else if (prom >= 3.0) {
            return "Aprobado";
        } else {
            return "Deficiente";
        }
    }

   
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

} 


