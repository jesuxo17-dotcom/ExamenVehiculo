package com.mycompany.examen;

public class TestVehiculo {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out), true, java.nio.charset.StandardCharsets.UTF_8));
        int anioActual = 2026;

        Automovil auto = new Automovil("A123", "Nissan", "Versa", 2020, 250000f, 4, "Gasolina");
        auto.imprimir();
        System.out.println("Antigüedad: " + auto.calcularAntiguedad(anioActual) + " años");
        System.out.println("Impuesto anual: $" + auto.pagarImpuestoAnual(anioActual));
        System.out.println();

        Camion camion = new Camion("C456", "Kenworth", "T680", 2018, 1500000f, 20, 3,
                "L-001", "Juan Pérez", "Calle 1, Mazatlán", "6691234567", 2);
        camion.imprimir();
        System.out.println("Antigüedad: " + camion.calcularAntiguedad(anioActual) + " años");
        System.out.println("Impuesto anual: $" + camion.pagarImpuestoAnual(anioActual));
        System.out.println("Sueldo conductor: $" + camion.calcularSueldoConductor());
        System.out.println("ISR: $" + camion.calcularISRConductor());
    }
}
