/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainvehiculo;
import java.time.Year;
/**
 *
 * @author User
 */
public class MainVehiculo {
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("【entity-Toyota¦canonical_name=Toyota】", "Corolla", 2020, 15000);
        System.out.println(v1);

        System.out.println("--- Recorriendo 250 km ---");
        v1.recorrer(250);
        System.out.println("Km: " + v1.getKilometraje());

        System.out.println("--- Intentando recorrer -50 (debe fallar) ---");
        v1.recorrer(-50);
        System.out.println("Km: " + v1.getKilometraje());
        System.out.println("--------------------");

        Vehiculo v2 = new Vehiculo("Mazda", "3", 2024, 0);
        System.out.println(v2);
        v2.recorrer(100);
        System.out.println("Despues de recorrer: " + v2);

        // Prueba de validacion
        try {
            Vehiculo malo = new Vehiculo("Malo", "X", 2030, 0);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double kilometraje;

    public Vehiculo(String marca, String modelo, int anio, double kilometraje) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Marca no puede estar vacia");
        }
        int anioActual = Year.now().getValue();
        if (anio < 1886 || anio > anioActual) {
            throw new IllegalArgumentException("Anio invalido: debe ser entre 1886 y " + anioActual);
        }
        if (kilometraje < 0) {
            throw new IllegalArgumentException("Kilometraje no puede ser negativo");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = kilometraje;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public double getKilometraje() { return kilometraje; }

    public void recorrer(double km) {
        if (km <= 0) {
            System.out.println("No se puede recorrer: km debe ser positivo");
            return;
        }
        kilometraje += km;
        System.out.println("Recorrido exitoso: +" + km + " km");
    }

    public int calcularAntiguedad() {
        return Year.now().getValue() - anio;
    }

    @Override
    public String toString() {
        return "Vehiculo: " + marca + " " + modelo + " | Anio: " + anio + " | Km: " + kilometraje + " | Antiguedad: " + calcularAntiguedad() + " anios";
    }
}