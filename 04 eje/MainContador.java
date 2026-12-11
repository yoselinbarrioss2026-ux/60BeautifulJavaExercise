/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maincontador;

/**
 *
 * @author User
 */
public class MainContador {
    public static void main(String[] args) {
        System.out.println("Global al inicio: " + Contador.getContadorGlobal());

        Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador(10);

        System.out.println("Creamos 3 contadores");
        System.out.println("Global ahora: " + Contador.getContadorGlobal()); // Debe ser 3
        System.out.println("c1 valor: " + c1.getValor());
        System.out.println("c3 valor: " + c3.getValor());

        c1.incrementar();
        c1.incrementar();
        System.out.println("c1 despues de incrementar 2 veces: " + c1.getValor());

        c3.decrementar();
        System.out.println("c3 despues de decrementar: " + c3.getValor());

        System.out.println("Global sigue siendo: " + Contador.getContadorGlobal());

        // Reiniciar el global
        Contador.reiniciarContadorGlobal();
        System.out.println("Global despues de reiniciar: " + Contador.getContadorGlobal());
        System.out.println("c1 sigue valiendo: " + c1.getValor() + " (no se borro, solo el global)");
    }
}

class Contador {
    private int valor;
    private static int contadorGlobal = 0;

    public Contador() {
        this(0);
    }

    public Contador(int valorInicial) {
        this.valor = valorInicial;
        contadorGlobal++; // Cada objeto nuevo sube el global
    }

    public void incrementar() {
        valor++;
    }

    public void decrementar() {
        valor--;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    // Metodo static: se llama con la CLASE, no con el objeto
    public static int getContadorGlobal() {
        return contadorGlobal;
    }

    public static void reiniciarContadorGlobal() {
        contadorGlobal = 0;
    }
}
