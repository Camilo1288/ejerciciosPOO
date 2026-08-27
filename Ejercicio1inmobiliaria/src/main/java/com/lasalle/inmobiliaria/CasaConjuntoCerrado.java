/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class CasaConjuntoCerrado extends CasaUrbana {
    
    private double valorAdministracion;
    private boolean tieneAreasComunes;

    public CasaConjuntoCerrado(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroHabitaciones, int numeroBanos,
            int numeroPisos, double valorAdministracion,
            boolean tieneAreasComunes) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                numeroHabitaciones, numeroBanos, numeroPisos);

        this.valorAdministracion = valorAdministracion;
        this.tieneAreasComunes = tieneAreasComunes;
    }

    public double getValorAdministracion() {
        return valorAdministracion;
    }

    public void setValorAdministracion(double valorAdministracion) {
        this.valorAdministracion = valorAdministracion;
    }

    public boolean isTieneAreasComunes() {
        return tieneAreasComunes;
    }

    public void setTieneAreasComunes(boolean tieneAreasComunes) {
        this.tieneAreasComunes = tieneAreasComunes;
    }
}
