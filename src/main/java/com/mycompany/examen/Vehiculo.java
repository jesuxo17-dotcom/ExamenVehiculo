package com.mycompany.examen;

public abstract class Vehiculo implements ImpuestoAnual, Imprimible {
    protected String serie;
    protected String marca;
    protected String modelo;
    protected int anioVehiculo;
    protected float precio;

    public Vehiculo(String serie, String marca, String modelo, int anioVehiculo, float precio) {
        this.serie = serie;
        this.marca = marca;
        this.modelo = modelo;
        this.anioVehiculo = anioVehiculo;
        this.precio = precio;
    }

    public int calcularAntiguedad(int anioActual) {
        return anioActual - anioVehiculo;
    }

    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getAnioVehiculo() { return anioVehiculo; }
    public void setAnioVehiculo(int anioVehiculo) { this.anioVehiculo = anioVehiculo; }
    public float getPrecio() { return precio; }
    public void setPrecio(float precio) { this.precio = precio; }
}
