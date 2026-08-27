/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class LocalComercial extends Local {
    
    private String centroComercial;
    
     public LocalComercial(int identificadorInmobiliario, String direccion,
            double area, double valorCompra, String localizacion,
            String centroComercial) {

        super(identificadorInmobiliario, direccion, area, valorCompra, localizacion);

        this.centroComercial = centroComercial;
    }

    public String getCentroComercial() {
        return centroComercial;
    }

    public void setCentroComercial(String centroComercial) {
        this.centroComercial = centroComercial;
    }
}
