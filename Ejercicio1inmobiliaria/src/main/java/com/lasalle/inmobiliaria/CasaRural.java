/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class CasaRural extends Casa {
     private double distanciaCabeceraMunicipal;
    private double altitudNivelMar;
    
     public CasaRural(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroHabitaciones, int numeroBanos,
            int numeroPisos, double distanciaCabeceraMunicipal,
            double altitudNivelMar) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                numeroHabitaciones, numeroBanos, numeroPisos);

        this.distanciaCabeceraMunicipal = distanciaCabeceraMunicipal;
        this.altitudNivelMar = altitudNivelMar;
    }
     public double getDistanciaCabeceraMunicipal() {
    return distanciaCabeceraMunicipal;
    }

    public double getAltitudNivelMar() {
    return altitudNivelMar;
    }

    public void setDistanciaCabeceraMunicipal(double distanciaCabeceraMunicipal) {
    this.distanciaCabeceraMunicipal = distanciaCabeceraMunicipal;
    }

     public void setAltitudNivelMar(double altitudNivelMar) {
    this.altitudNivelMar = altitudNivelMar;
   }
}
