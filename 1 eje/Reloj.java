/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reloj;

/**
 *
 * @author User
 */
public class Reloj {
    public static void main(String[] args) {
        RelojDigital reloj = new RelojDigital(23, 59, 59, true);
        System.out.println("Antes: " + reloj.obtenerHoraFormateada());
        reloj.avanzarSegundo();
        System.out.println("Despues: " + reloj.obtenerHoraFormateada());

        RelojDigital reloj2 = new RelojDigital(14, 30, 5, false);
        System.out.println("Modo 12h: " + reloj2.obtenerHoraFormateada());
        reloj2.setModo24Horas(true);
        System.out.println("Modo 24h: " + reloj2.obtenerHoraFormateada());
    }
}

class RelojDigital {
    private int hora;
    private int minuto;
    private int segundo;
    private boolean modo24Horas;

    public RelojDigital() {
        this(0, 0, 0, true);
    }

    public RelojDigital(int hora, int minuto, int segundo, boolean modo24Horas) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("Hora invalida: debe estar entre 0 y 23");
        }
        if (minuto < 0 || minuto > 59) {
            throw new IllegalArgumentException("Minuto invalido: debe estar entre 0 y 59");
        }
        if (segundo < 0 || segundo > 59) {
            throw new IllegalArgumentException("Segundo invalido: debe estar entre 0 y 59");
        }
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
        this.modo24Horas = modo24Horas;
    }

    public void setModo24Horas(boolean modo24Horas) {
        this.modo24Horas = modo24Horas;
    }

    public void avanzarSegundo() {
        segundo++;
        if (segundo == 60) {
            segundo = 0;
            minuto++;
            if (minuto == 60) {
                minuto = 0;
                hora++;
                if (hora == 24) {
                    hora = 0;
                }
            }
        }
    }

    public String obtenerHoraFormateada() {
        if (modo24Horas) {
            return String.format("%02d:%02d:%02d", hora, minuto, segundo);
        } else {
            int hora12 = hora % 12;
            if (hora12 == 0) {
                hora12 = 12;
            }
            String ampm = (hora < 12) ? "AM" : "PM";
            return String.format("%02d:%02d:%02d %s", hora12, minuto, segundo, ampm);
        }
    }
}
    

