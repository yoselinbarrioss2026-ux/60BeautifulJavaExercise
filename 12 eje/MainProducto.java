/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainproducto;

/**
 *
 * @author User
 */
public class MainProducto {

    public static void main(String[] args) {
        Producto p1 = new Producto("Laptop", 1200.0, 10);
        System.out.println(p1);
        System.out.println("Valor inventario: " + p1.calcularValorInventario());
        System.out.println("--------------------");

        System.out.println("--- Vendiendo 3 ---");
        p1.vender(3);
        System.out.println("Stock: " + p1.getStock());

        System.out.println("--- Intentando vender 20 (debe fallar) ---");
        p1.vender(20);
        System.out.println("Stock: " + p1.getStock());

        System.out.println("--- Reponiendo 5 ---");
        p1.reponer(5);
        System.out.println("Stock: " + p1.getStock());
        System.out.println("Valor inventario final: " + p1.calcularValorInventario());

        // Prueba de validacion
        try {
            Producto malo = new Producto("Malo", -100, 5);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Producto {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("Precio no puede ser negativo");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede vender: cantidad debe ser positiva");
            return;
        }
        if (cantidad > stock) {
            System.out.println("No se puede vender " + cantidad + ": solo hay " + stock + " en stock");
            return;
        }
        stock -= cantidad;
        System.out.println("Venta exitosa: " + cantidad + " x " + nombre);
    }

    public void reponer(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede reponer: cantidad debe ser positiva");
            return;
        }
        stock += cantidad;
        System.out.println("Reposicion exitosa: +" + cantidad);
    }

    public double calcularValorInventario() {
        return precio * stock;
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + " | Precio: " + precio + " | Stock: " + stock;
    }
}