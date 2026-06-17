package com.clases;

public class Televisor extends ProductoElectrodomestico {

    // Atributos propios del televisor
    private int tamanoPantalla; 
    private String resolucion;

    public Televisor(String nombre, double precio,
                    int cantidadDisponible,
                    int tamanoPantalla,
                    String resolucion) {

        // Llama al constructor del padre 
        super(nombre, precio, cantidadDisponible);

        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public int getTamanoPantalla() { 
        return tamanoPantalla;
    }

    public void setTamanoPantalla(int tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    // Sobrescribimos el método del padre para mostrar info especifica de la clase televisor
    @Override
    public void mostrarInformacion() {

        System.out.println("\n--- TELEVISOR ---");

        super.mostrarInformacion();

        System.out.println("Tamaño Pantalla: "
                + tamanoPantalla + " pulgadas");

        System.out.println("Resolución: "
                + resolucion);
    }
}
