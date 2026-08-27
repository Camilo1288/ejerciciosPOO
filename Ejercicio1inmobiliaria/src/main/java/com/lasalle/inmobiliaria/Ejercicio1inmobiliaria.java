/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.lasalle.inmobiliaria;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Ejercicio1inmobiliaria {

    public static void main(String[] args) {
       // Lista donde se almacenarán todos los inmuebles
        ArrayList<Inmueble> inmuebles = new ArrayList<>();

        // Crear una casa rural
        CasaRural casaRural = new CasaRural(
                1,
                "Vereda El Rosal",
                180.0,
                350000000,
                4,
                3,
                2,
                5.0,
                1200.0
        );

        // Crear una casa en conjunto cerrado
        CasaConjuntoCerrado casaUrbana = new CasaConjuntoCerrado(
        2,
        "Calle 80 # 20-30",
        150.0,
        500000000,
        4,
        3,
        2,
        350000,
        true
        );
        // Crear una casa independiente
        CasaIndependiente casaIndependiente = new CasaIndependiente(
        7,
        "Carrera 50 # 30-40",
        140.0,
        420000000,
        3,
        2,
        2
        );
        // Crear un apartaestudio
        ApartaEstudio apartaEstudio = new ApartaEstudio(
                3,
                "Carrera 15 # 40-20",
                45.0,
                180000000,
                1,
                200000
        );

        // Crear un apartamento familiar
        ApartamentoFamiliar apartamentoFamiliar = new ApartamentoFamiliar(
                4,
                "Calle 100 # 15-25",
                90.0,
                320000000,
                3,
                2,
                300000
        );

        // Crear un local comercial
        LocalComercial localComercial = new LocalComercial(
                5,
                "Centro Comercial Central",
                70.0,
                450000000,
                "Primer piso",
                "Centro Comercial Central"
        );

        // Crear una oficina
        Oficina oficina = new Oficina(
                6,
                "Carrera 7 # 70-10",
                60.0,
                280000000,
                "Piso 8",
                false
        );

        // Agregar todos los objetos a la lista
        inmuebles.add(casaRural);
        inmuebles.add(casaUrbana);
inmuebles.add(casaIndependiente);
        inmuebles.add(apartaEstudio);
        inmuebles.add(apartamentoFamiliar);
        inmuebles.add(localComercial);
        inmuebles.add(oficina);

        // Mostrar cantidad de inmuebles almacenados
        System.out.println("Cantidad de inmuebles: " + inmuebles.size());
    
        System.out.println("\nLISTA DE INMUEBLES");
        
        for (Inmueble inmueble : inmuebles) {
    System.out.println("----------------------------");
    System.out.println("Tipo: " + inmueble.getClass().getSimpleName());
    System.out.println("Identificador: " + inmueble.getIdentificadorInmobiliario());
    System.out.println("Dirección: " + inmueble.getDireccion());
    System.out.println("Área: " + inmueble.getArea() + " m2");
    System.out.println("Valor de compra: $" + inmueble.getValorCompra());
      }
    }
    
}
