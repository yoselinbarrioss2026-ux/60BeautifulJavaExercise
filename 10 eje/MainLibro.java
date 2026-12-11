/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainlibro;

/**
 *
 * @author User
 */
public class MainLibro {
    public static void main(String[] args) {
        Libro l1 = new Libro("Cien Anos de Soledad", "Gabriel Garcia Marquez", "978-0307474728", 432);
        System.out.println(l1);
        System.out.println("Disponible? " + l1.isDisponible());

        System.out.println("--- Prestando ---");
        l1.prestar();
        System.out.println("Disponible? " + l1.isDisponible());

        System.out.println("--- Intentando prestar otra vez (debe fallar) ---");
        l1.prestar();

        System.out.println("--- Devolviendo ---");
        l1.devolver();
        System.out.println("Disponible? " + l1.isDisponible());

        System.out.println("--- Intentando devolver otra vez (debe fallar) ---");
        l1.devolver();

        // Prueba de validacion
        try {
            Libro malo = new Libro("Malo", "Autor", "123", -10);
            System.out.println("Esto no debe salir: " + malo);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private int numeroPaginas;
    private boolean disponible;

    public Libro(String titulo, String autor, String isbn, int numeroPaginas) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Titulo no puede estar vacio");
        }
        if (numeroPaginas <= 0) {
            throw new IllegalArgumentException("Numero de paginas debe ser positivo");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
        this.disponible = true; // Al crear, esta disponible
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public int getNumeroPaginas() { return numeroPaginas; }
    public boolean isDisponible() { return disponible; }

    public void prestar() {
        if (!disponible) {
            System.out.println("No se puede prestar '" + titulo + "': ya esta prestado");
            return;
        }
        disponible = false;
        System.out.println("Libro '" + titulo + "' prestado con exito");
    }

    public void devolver() {
        if (disponible) {
            System.out.println("No se puede devolver '" + titulo + "': ya estaba disponible");
            return;
        }
        disponible = true;
        System.out.println("Libro '" + titulo + "' devuelto con exito");
    }

    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "Prestado";
        return "Libro: " + titulo + " | Autor: " + autor + " | ISBN: " + isbn + " | Paginas: " + numeroPaginas + " | Estado: " + estado;
    }
}