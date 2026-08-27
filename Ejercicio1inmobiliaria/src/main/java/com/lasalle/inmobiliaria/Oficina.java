/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Oficina extends Local {
    
    private boolean esDelGobierno;

    public Oficina(int identificadorInmobiliario, String direccion,
            double area, double valorCompra, String localizacion,
            boolean esDelGobierno) {

        super(identificadorInmobiliario, direccion, area, valorCompra, localizacion);

        this.esDelGobierno = esDelGobierno;
    }

    public boolean isEsDelGobierno() {
        return esDelGobierno;
    }

    public void setEsDelGobierno(boolean esDelGobierno) {
        this.esDelGobierno = esDelGobierno;
    }
}
