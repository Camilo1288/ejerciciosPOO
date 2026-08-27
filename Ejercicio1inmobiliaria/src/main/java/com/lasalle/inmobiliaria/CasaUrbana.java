/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class CasaUrbana extends Casa {
    private boolean conjuntoCerrado;
    private double valorAdministracion;
    private boolean tieneAreasComunes;

    public CasaUrbana(int identificadorInmobiliario, String direccion,
            double area, double valorCompra,
            int numeroHabitaciones, int numeroBanos,
            int numeroPisos, boolean conjuntoCerrado,
            double valorAdministracion, boolean tieneAreasComunes) {

        super(identificadorInmobiliario, direccion, area, valorCompra,
                numeroHabitaciones, numeroBanos, numeroPisos);

        this.conjuntoCerrado = conjuntoCerrado;
        this.valorAdministracion = valorAdministracion;
        this.tieneAreasComunes = tieneAreasComunes;
    }
    public boolean isConjuntoCerrado() {
    return conjuntoCerrado;
    }

    public void setConjuntoCerrado(boolean conjuntoCerrado) {
        this.conjuntoCerrado = conjuntoCerrado;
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
