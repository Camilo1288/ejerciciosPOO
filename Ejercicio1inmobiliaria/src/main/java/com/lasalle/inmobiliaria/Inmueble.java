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
    
    private int identificadorInmobiliario;
    private String direccion;
    private double area;
    private double valorCompra;
    
    public Inmueble(int identificadorInmobiliario,String direccion, double area, double valorcompra){
        this.identificadorInmobiliario=identificadorInmobiliario;
        this.direccion=direccion;
        this.area=area;
        this.valorCompra=valorcompra;
        
    }
    public int getIdentificadorInmobiliario(){
        return identificadorInmobiliario;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public double getArea() {
        return area;
    }
    
    public double getValorCompra() {
        return valorCompra;  
    }
    
    public void setIdentificadorInmobiliario(int identificadorInmobiliario){
        this.identificadorInmobiliario=identificadorInmobiliario;
    }
    
    public void setDireccion(String direccion){
        this.direccion=direccion;
    }
 
    public void setArea(double area){
        this.area=area;
    }
    
    public void setValorCompra(double valorCompra){
        this.valorCompra=valorCompra;
    }
    
}
