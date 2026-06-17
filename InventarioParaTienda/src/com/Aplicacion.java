package com;

import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;


public class Aplicacion { 
    public static void main(String[] args) {

        // Crear una instancia de la tienda electrónica
        TiendaElectronica tienda = new TiendaElectronica();

        // Crear algunos productos electrónicos 
        ComputadoraPortatil laptop = new ComputadoraPortatil(
                "Notebook",
                1.000,
                10,
                "Acer",
                5,
                123456
        );

        Televisor tv = new Televisor(
                "Smart TV",
                800,
                5,
                55,
                "4K"
        );

        // Agregar los productos a la tienda 
        tienda.agregarProducto(laptop);
        tienda.agregarProducto(tv);

        // Mostrar el inventario de la tienda
        tienda.mostrarInventario();

        // Realizar una venta de un producto
        tienda.venderProducto("Notebook");

        // Mostrar el inventario después de la venta
        tienda.mostrarInventario();
    }
}
