/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.ejercicio2vendedores;

/**
 *
 * @author Usuario
 */
public class Vendedor {
    
     private int id;
    private String nombre;
    private double ventasBrutas;

    public Vendedor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.ventasBrutas = 0;
    }

    public void registrarVenta(Articulo articulo) {
        ventasBrutas += articulo.getPrecio();
    }

    public double calcularIngresos() {
        return 200 + (ventasBrutas * 0.09);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getVentasBrutas() {
        return ventasBrutas;
    }
}
