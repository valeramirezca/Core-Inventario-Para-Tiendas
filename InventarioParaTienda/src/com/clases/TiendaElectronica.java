package com.clases;
import java.util.ArrayList;
public class TiendaElectronica {
    
    // Atributo para almacenar el inventario de productos electrónicos
    private ArrayList<ProductoElectrodomestico> inventario;
    
    public TiendaElectronica() {
        this.inventario = new ArrayList<>();
    }

    // Método para agregar un producto al inventario
    public void agregarProducto(ProductoElectrodomestico producto) {
        inventario.add(producto);
    }
    // Método para mostrar todos los productos en el inventario
    public void mostrarInventario() {
        System.out.println("=== Inventario de la Tienda Electrónica ===");
        for (ProductoElectrodomestico producto : inventario) {
            producto.mostrarInformacion();
        }
    }
    // Método para buscar un producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : inventario) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null; // Retorna null si no se encuentra el producto
    }
    //Método para realizar una venta de un producto, reduce la cantidad disponible del producto.
    //Si la cantidad disopnible del producto ha llegado a 0, no reduce la cantidad y muestra un mensaje indicando que el producto está agotado.
    public void venderProducto(String nombre) {
        ProductoElectrodomestico producto = buscarProducto(nombre);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Producto vendido: " + producto.getNombre());
            } else {
                System.out.println("El producto '" + producto.getNombre() + "' está agotado.");
            }
        } else {
            System.out.println("Producto '" + nombre + "' no encontrado en el inventario.");
        }
    }

}