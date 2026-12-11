/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainconversor;

/**
 *
 * @author User
 */
public class MainConversor {
    public static void main(String[] args) {
        System.out.println("25 C a F: " + ConversorUnidades.celsiusAFahrenheit(25));
        System.out.println("77 F a C: " + ConversorUnidades.fahrenheitACelsius(77));

        System.out.println("2 metros a pies: " + ConversorUnidades.metrosAPies(2));
        System.out.println("6.56 pies a metros: " + ConversorUnidades.piesAMetros(6.56));

        System.out.println("10 kg a libras: " + ConversorUnidades.kilogramosALibras(10));
        System.out.println("22.04 libras a kg: " + ConversorUnidades.librasAKilogramos(22.04));

        System.out.println("100 C a F (agua hirviendo): " + ConversorUnidades.celsiusAFahrenheit(100));
    }
}

final class ConversorUnidades {

    // Constructor privado: nadie puede hacer new ConversorUnidades()
    private ConversorUnidades() {
    }

    // Temperatura
    public static double celsiusAFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    // Longitud
    public static double metrosAPies(double metros) {
        return metros * 3.28084;
    }

    public static double piesAMetros(double pies) {
        return pies / 3.28084;
    }

    // Peso
    public static double kilogramosALibras(double kg) {
        return kg * 2.20462;
    }

    public static double librasAKilogramos(double libras) {
        return libras / 2.20462;
    }
}