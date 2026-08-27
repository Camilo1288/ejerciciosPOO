/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lasalle.inmobiliaria;

/**
 *
 * @author Usuario
 */
public class Inmueble {
    
    private String direccion;
    private double area;
    private double precio;
    
    public Inmueble(String direccion, double area, double precio){
        this.direccion=direccion;
        this.area=area;
        this.precio=precio;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public double getArea() {
        return area;
    }
    
    public double getPrecio() {
        return precio;  
    }
    
    public void setDireccion(String direccion){
        this.direccion=direccion;
    }
 
    public void setArea(double area){
        this.area=area;
    }
    
    public void setPrecio(double precio){
        this.precio=precio;
    }
    
}
