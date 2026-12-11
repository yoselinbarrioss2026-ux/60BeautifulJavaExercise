/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainempleado;

/**
 *
 * @author User
 */
public class MainEmpleado {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Ana Lopez", "Programadora", 2000000);
        System.out.println(e1);
        System.out.println("Salario anual: " + e1.calcularSalarioAnual());
        System.out.println("--------------------");

        System.out.println("--- Aumentando 10% ---");
        e1.aumentarSalario(10);
        System.out.println("Nuevo salario: " + e1.getSalario());
        System.out.println("Nuevo salario anual: " + e1.calcularSalarioAnual());
        System.out.println("--------------------");

        System.out.println("--- Intentando aumentar -5% (debe fallar) ---");
        e1.aumentarSalario(-5);
        System.out.println("Salario: " + e1.getSalario());

        // Prueba de validacion
        try {
            Empleado malo = new Empleado("Malo", "Nada", -1000);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Empleado {
    private String nombre;
    private String cargo;
    private double salario;

    public Empleado(String nombre, String cargo, double salario) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if (salario < 0) {
            throw new IllegalArgumentException("Salario no puede ser negativo");
        }
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    }

    public String getNombre() { return nombre; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void aumentarSalario(double porcentaje) {
        if (porcentaje < 0) {
            System.out.println("No se puede aumentar: porcentaje debe ser positivo");
            return;
        }
        double aumento = salario * porcentaje / 100.0;
        salario += aumento;
        System.out.println("Aumento exitoso: +" + porcentaje + "% = +" + aumento);
    }

    public double calcularSalarioAnual() {
        return salario * 12;
    }

    @Override
    public String toString() {
        return "Empleado: " + nombre + " | Cargo: " + cargo + " | Salario mensual: " + salario;
    }
}