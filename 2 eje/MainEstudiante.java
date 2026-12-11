/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicios;

/**
 *
 * @author User
 */
public class MainEstudiante {
   
    public static void main(String[] args) {

        System.out.println("=== ESTUDIANTE 1 ===");
        Estudiante e1 = new Estudiante("001", "Ana Gomez", "Ingenieria");
        e1.asignarNota(0, 4.5);
        e1.asignarNota(1, 3.8);
        e1.asignarNota(2, 4.0);
        e1.asignarNota(3, 2.5);
        e1.asignarNota(1, 6.0);
        e1.asignarNota(5, 4.0);

        mostrarEstudiante(e1);

        System.out.println("\n=== ESTUDIANTE 2 ===");
        double[] notasLuis = {5.0, 4.2, 4.0, 4.8};
        Estudiante e2 = new Estudiante("002", "Luis Perez", "Derecho", notasLuis);
        mostrarEstudiante(e2);

        System.out.println("\n=== ESTUDIANTE 3 - Sin notas ===");
        Estudiante e3 = new Estudiante("003", "Maria Lopez", "Medicina");
        mostrarEstudiante(e3);
    }

    public static void mostrarEstudiante(Estudiante e) {
        System.out.println("Codigo: " + e.getCodigo());
        System.out.println("Nombre: " + e.getNombre());
        System.out.println("Carrera: " + e.getCarrera());
        System.out.print("Notas: ");
        for (int i = 0; i < 4; i++) {
            System.out.print(e.getNota(i) + " ");
        }
        System.out.println();
        System.out.println("Promedio: " + e.calcularPromedio());
        System.out.println("Estado: " + e.obtenerEstado());
    }
}


