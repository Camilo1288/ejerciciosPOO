/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Vivienda extends Inmueble {
    
    
     private int numeroHabitaciones;
    private int numeroBanos;

    public Vivienda(int identificadorInmobiliario, String direccion,
                    double area, double valorCompra,
                    int numeroHabitaciones, int numeroBanos) {

        super(identificadorInmobiliario, direccion, area, valorCompra);

        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }
    
   public int getNumeroBanos() {
    return numeroBanos;
}

public int getNumeroHabitaciones() {
    return numeroHabitaciones;
}

public void setNumeroHabitaciones(int numeroHabitaciones) {
    this.numeroHabitaciones = numeroHabitaciones;
}

public void setNumeroBanos(int numeroBanos) {
    this.numeroBanos = numeroBanos;
   }
}
