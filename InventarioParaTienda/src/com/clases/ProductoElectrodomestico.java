package com.clases; 

public class ProductoElectrodomestico {

    // Atributos comunes para todos los productos
    private String nombre;
    private double precio;
    private int cantidadDisponible;

    // Constructor completo para inicializar todos los atributos del producto
    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Constructor sobrecargado para inicializar solo nombre y precio, dejando cantidadDisponible en 0
    public ProductoElectrodomestico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;
    }

    // Getters para acceder a los atributos del producto
    public String getNombre() { // Devuelve el nombre del producto
        return nombre;
    }

    public double getPrecio() { // Devuelve el precio del producto
        return precio;
    }

    public int getCantidadDisponible() { // Devuelve la cantidad disponible del producto
        return cantidadDisponible;
    }

    // Setters para modificar los atributos del producto
// El setter para nombre permite actualizar el nombre del producto   
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
// El setter para precio permite actualizar el precio del producto
    public void setPrecio(double precio) {
        this.precio = precio;
    }
// El setter para cantidadDisponible permite actualizar la cantidad disponible del producto
    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    // Muestra información básica del producto en la consola
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre); // Muestra el nombre del producto
        System.out.println("Precio: $" + precio); // Muestra el precio del producto
        System.out.println("Cantidad Disponible: " + cantidadDisponible); // Muestra la cantidad disponible del producto
    }
}
    

