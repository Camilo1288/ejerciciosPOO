/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class CasaIndependiente extends CasaUrbana {
    
    public CasaIndependiente(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroHabitaciones, int numeroBanos,
            int numeroPisos) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                numeroHabitaciones, numeroBanos, numeroPisos);
    }
}
