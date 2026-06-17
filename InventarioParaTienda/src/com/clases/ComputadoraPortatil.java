package com.clases; 

public class ComputadoraPortatil extends ProductoElectrodomestico {

    // Atributos propios de la computadora portátil 
    private String marca;
    private int ram; // en GB
    private int numeroSerie; // en GB
// Constructor completo para inicializar todos los atributos de la computadora portátil
    public ComputadoraPortatil(String nombre, double precio,
                            int cantidadDisponible,
                            String marca,
                            int ram,
                            int numeroSerie) {

        // Llama al constructor del padre
        super(nombre, precio, cantidadDisponible);

        this.marca = marca;
        this.ram = ram;
        this.numeroSerie = numeroSerie;
    }

    public String getMarca() { //
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    // Sobrescribimos el método del padre
    @Override
    public void mostrarInformacion() {

        System.out.println("\n--- COMPUTADORA PORTÁTIL ---");

        super.mostrarInformacion();

        System.out.println("Marca: " + marca);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Número de Serie: " + numeroSerie);
    }
    
}
