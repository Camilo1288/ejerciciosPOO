/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Casa extends Vivienda {
    private int numeroPisos;
    public Casa(int identificadorInmobiliario, String direccion,
        double area, double valorCompra,
        int numeroHabitaciones, int numeroBanos,
        int numeroPisos) {

    super(identificadorInmobiliario, direccion, area, valorCompra,
            numeroHabitaciones, numeroBanos);

    this.numeroPisos = numeroPisos;
}
    public int getNumeroPisos() {
    return numeroPisos;
}

public void setNumeroPisos(int numeroPisos) {
    this.numeroPisos = numeroPisos;
}
}
