/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maincuenta;

/**
 *
 * @author User
 */
public class MainCuenta {
    public static void main(String[] args) {
        CuentaBancaria c1 = new CuentaBancaria("Juan Perez", "123456789", 1000);
        System.out.println(c1);

        System.out.println("--- Depositando 500 ---");
        c1.depositar(500);
        System.out.println("Saldo: " + c1.getSaldo());

        System.out.println("--- Retirando 300 ---");
        c1.retirar(300);
        System.out.println("Saldo: " + c1.getSaldo());

        System.out.println("--- Intentando retirar 5000 (debe fallar) ---");
        c1.retirar(5000);
        System.out.println("Saldo: " + c1.getSaldo());

        System.out.println("--- Intentando depositar -100 (debe fallar) ---");
        c1.depositar(-100);
        System.out.println("Saldo final: " + c1.getSaldo());

        // Prueba de validacion
        try {
            CuentaBancaria mala = new CuentaBancaria("Malo", "999", -500);
            System.out.println("Esto no debe salir: " + mala);
        } catch (IllegalArgumentException e) {
            System.out.println("Error bien atrapado: " + e.getMessage());
        }
    }
}

class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular no puede estar vacio");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial no puede ser negativo");
        }
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public String getTitular() { return titular; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("No se puede depositar: monto debe ser positivo");
            return;
        }
        saldo += monto;
        System.out.println("Deposito exitoso: " + monto);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("No se puede retirar: monto debe ser positivo");
            return;
        }
        if (monto > saldo) {
            System.out.println("No se puede retirar " + monto + ": saldo insuficiente (" + saldo + ")");
            return;
        }
        saldo -= monto;
        System.out.println("Retiro exitoso: " + monto);
    }

    @Override
    public String toString() {
        return "Cuenta: " + numeroCuenta + " | Titular: " + titular + " | Saldo: " + saldo;
    }
}