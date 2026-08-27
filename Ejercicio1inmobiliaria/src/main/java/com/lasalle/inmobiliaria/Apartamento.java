/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Apartamento extends Vivienda {
    private double valorAdministracion;

    public Apartamento(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroHabitaciones, int numeroBanos,
            double valorAdministracion) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                numeroHabitaciones, numeroBanos);

        this.valorAdministracion = valorAdministracion;
    }

    public double getValorAdministracion() {
        return valorAdministracion;
    }

    public void setValorAdministracion(double valorAdministracion) {
        this.valorAdministracion = valorAdministracion;
    }
}
