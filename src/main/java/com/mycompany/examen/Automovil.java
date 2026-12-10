package com.mycompany.examen;

public class Automovil extends Vehiculo {
    private int numPuertas;
    private String tipoCombustible;

    public Automovil(String serie, String marca, String modelo, int anioVehiculo, float precio,
                     int numPuertas, String tipoCombustible) {
        super(serie, marca, modelo, anioVehiculo, precio);
        this.numPuertas = numPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    public int getNumPuertas() { return numPuertas; }
    public void setNumPuertas(int numPuertas) { this.numPuertas = numPuertas; }
    public String getTipoCombustible() { return tipoCombustible; }
    public void setTipoCombustible(String tipoCombustible) { this.tipoCombustible = tipoCombustible; }

    @Override
    public float pagarImpuestoAnual(int anioActual) {
        return precio * TASA_BASE;
    }

    @Override
    public void imprimir() {
        System.out.println("=== AUTOMOVIL ===");
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anioVehiculo);
        System.out.println("Precio: $" + precio);
        System.out.println("Puertas: " + numPuertas);
        System.out.println("Combustible: " + tipoCombustible);
    }
}
