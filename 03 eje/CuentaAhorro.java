/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cuentaahorro;

/**
 *
 * @author User
 */
public class CuentaAhorro {

    public static void main(String[] args) {
        CuentaAhorroSimple cuenta = new CuentaAhorroSimple("Juan Perez", 1000000, 0.02);

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo inicial: " + cuenta.getSaldoActual());

        
        cuenta.aplicarInteresMensual();
        System.out.println("Saldo despues de 1 mes: " + cuenta.getSaldoActual());

        
        System.out.println("Simulacion a 12 meses: " + cuenta.simularMeses(12));
        System.out.println("Simulacion a 24 meses: " + cuenta.simularMeses(24));
        System.out.println("Simulacion a 36 meses: " + cuenta.simularMeses(36));
        System.out.println("Saldo real sigue siendo: " + cuenta.getSaldoActual());

                cuenta.depositar(-5000);
        cuenta.retirar(-1000);
        System.out.println("Simulacion con 0 meses: " + cuenta.simularMeses(0));
    }
}

class CuentaAhorroSimple {
    private String titular;
    private double saldoActual;
    private double tasaInteresMensual;

    public CuentaAhorroSimple(String titular, double saldoActual, double tasaInteresMensual) {
        if (saldoActual < 0) {
            throw new IllegalArgumentException("Saldo inicial debe ser positivo");
        }
        if (tasaInteresMensual < 0 || tasaInteresMensual > 0.2) {
            throw new IllegalArgumentException("Tasa debe estar entre 0 y 0.2 (20%)");
        }
        this.titular = titular;
        this.saldoActual = saldoActual;
        this.tasaInteresMensual = tasaInteresMensual;
    }

    public String getTitular() { return titular; }
    public double getSaldoActual() { return saldoActual; }
    public double getTasaInteresMensual() { return tasaInteresMensual; }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("No se puede depositar valores negativos o cero");
            return;
        }
        saldoActual += valor;
    }

    public void retirar(double valor) {
        if (valor <= 0) {
            System.out.println("No se puede retirar valores negativos o cero");
            return;
        }
        if (valor > saldoActual) {
            System.out.println("Saldo insuficiente");
            return;
        }
        saldoActual -= valor;
    }

    
    public void aplicarInteresMensual() {
        saldoActual = saldoActual + (saldoActual * tasaInteresMensual);
    }

    
    public double simularMeses(int numeroMeses) {
        if (numeroMeses <= 0) {
            System.out.println("Numero de meses debe ser mayor a 0");
            return saldoActual;
        }
        double saldoFuturo = saldoActual;
        for (int i = 0; i < numeroMeses; i++) {
            saldoFuturo = saldoFuturo + (saldoFuturo * tasaInteresMensual);
        }
        return saldoFuturo;
    }

    @Override
    public String toString() {
        return "Cuenta de " + titular + " - Saldo: " + saldoActual;
    }
}
    
