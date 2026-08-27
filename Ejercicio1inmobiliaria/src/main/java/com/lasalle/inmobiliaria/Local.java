/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Local extends Inmueble {
    private String localizacion;

    public Local(int identificadorInmobiliario, String direccion,
            double area, double valorCompra, String localizacion) {

        super(identificadorInmobiliario, direccion, area, valorCompra);

        this.localizacion = localizacion;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }
}
