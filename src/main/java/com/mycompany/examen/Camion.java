package com.mycompany.examen;

public class Camion extends Vehiculo {
    private int toneladasCarga;
    private int numeroEjes;
    private Conductor conductor;

    public Camion(String serie, String marca, String modelo, int anioVehiculo, float precio,
                  int toneladasCarga, int numeroEjes,
                  String numLicencia, String nombre, String domicilio, String telefono, int tipoConductor) {
        super(serie, marca, modelo, anioVehiculo, precio);
        this.toneladasCarga = toneladasCarga;
        this.numeroEjes = numeroEjes;
        // Composición: el Camion crea a su propio Conductor
        this.conductor = new Conductor(numLicencia, nombre, domicilio, telefono, tipoConductor);
    }

    public int getToneladasCarga() { return toneladasCarga; }
    public void setToneladasCarga(int toneladasCarga) { this.toneladasCarga = toneladasCarga; }
    public int getNumeroEjes() { return numeroEjes; }
    public void setNumeroEjes(int numeroEjes) { this.numeroEjes = numeroEjes; }
    public Conductor getConductor() { return conductor; }

    @Override
    public float pagarImpuestoAnual(int anioActual) {
        return precio * TASA_BASE + toneladasCarga * 100;
    }

    public float calcularSueldoConductor() {
        return conductor.getTipoConductor() == 1 ? 8000f : 12000f;
    }

    public float calcularISRConductor() {
        return calcularSueldoConductor() * 0.10f;
    }

    @Override
    public void imprimir() {
        System.out.println("=== CAMION ===");
        System.out.println("Serie: " + serie);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anioVehiculo);
        System.out.println("Precio: $" + precio);
        System.out.println("Toneladas de carga: " + toneladasCarga);
        System.out.println("Número de ejes: " + numeroEjes);
        System.out.println("Conductor: " + conductor.getNombre() + " (licencia " + conductor.getNumLicencia() + ")");
    }
}
