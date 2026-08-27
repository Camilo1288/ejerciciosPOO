/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.lasalle.ejercicio2vendedores;

/**
 *
 * @author Usuario
 */
public class Ejercicio2Vendedores {

    public static void main(String[] args) {
        
         // Crear 20 artículos de diferentes categorías
        Articulo[] articulos = {
            new Articulo(1, "Laptop", "Tecnologia", 2500),
            new Articulo(2, "Mouse", "Tecnologia", 80),
            new Articulo(3, "Teclado", "Tecnologia", 150),
            new Articulo(4, "Monitor", "Tecnologia", 700),
            new Articulo(5, "Celular", "Tecnologia", 1800),

            new Articulo(6, "Camisa", "Ropa", 100),
            new Articulo(7, "Pantalon", "Ropa", 150),
            new Articulo(8, "Zapatos", "Ropa", 220),
            new Articulo(9, "Chaqueta", "Ropa", 300),
            new Articulo(10, "Gorra", "Ropa", 60),

            new Articulo(11, "Mesa", "Hogar", 400),
            new Articulo(12, "Silla", "Hogar", 180),
            new Articulo(13, "Lampara", "Hogar", 90),
            new Articulo(14, "Escritorio", "Hogar", 500),
            new Articulo(15, "Sofa", "Hogar", 900),

            new Articulo(16, "Balon", "Deportes", 120),
            new Articulo(17, "Raqueta", "Deportes", 250),
            new Articulo(18, "Bicicleta", "Deportes", 1200),
            new Articulo(19, "Guantes", "Deportes", 80),
            new Articulo(20, "Mancuernas", "Deportes", 300)
        };

        // Crear vendedores
        Vendedor vendedor1 = new Vendedor(1, "Carlos");
        Vendedor vendedor2 = new Vendedor(2, "Laura");

        // Registrar artículos vendidos durante la semana
        vendedor1.registrarVenta(articulos[0]);
        vendedor1.registrarVenta(articulos[1]);
        vendedor1.registrarVenta(articulos[4]);

        vendedor2.registrarVenta(articulos[7]);
        vendedor2.registrarVenta(articulos[14]);
        vendedor2.registrarVenta(articulos[17]);

        // Mostrar ingresos de todos los vendedores
        System.out.println("=== INGRESOS DE VENDEDORES ===");

        System.out.println("Vendedor: " + vendedor1.getNombre());
        System.out.println("Ventas brutas: $" + vendedor1.getVentasBrutas());
        System.out.println("Ingreso semanal: $" + vendedor1.calcularIngresos());

        System.out.println("----------------------------");

        System.out.println("Vendedor: " + vendedor2.getNombre());
        System.out.println("Ventas brutas: $" + vendedor2.getVentasBrutas());
        System.out.println("Ingreso semanal: $" + vendedor2.calcularIngresos());
    
    }
}
