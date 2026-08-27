/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class ApartaEstudio extends Apartamento {
    
 public ApartaEstudio(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroBanos, double valorAdministracion) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                1, numeroBanos, valorAdministracion);
    }
             
}
