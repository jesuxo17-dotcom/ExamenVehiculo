package com.mycompany.examen;

public class Conductor {
    private String numLicencia;
    private String nombre;
    private String domicilio;
    private String telefono;
    private int tipoConductor;

    public Conductor(String numLicencia, String nombre, String domicilio, String telefono, int tipoConductor) {
        this.numLicencia = numLicencia;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.telefono = telefono;
        this.tipoConductor = tipoConductor;
    }

    public String getNumLicencia() { return numLicencia; }
    public void setNumLicencia(String numLicencia) { this.numLicencia = numLicencia; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDomicilio() { return domicilio; }
    public void setDomicilio(String domicilio) { this.domicilio = domicilio; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getTipoConductor() { return tipoConductor; }
    public void setTipoConductor(int tipoConductor) { this.tipoConductor = tipoConductor; }
}
