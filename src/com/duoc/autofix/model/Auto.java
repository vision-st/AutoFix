package com.duoc.autofix.model;

public class Auto extends Vehiculo{

    private int cantPuertas;

    public Auto(String patente, String marca, String modelo, int cantPuertas) {
        super(patente, marca, modelo);
        this.cantPuertas = cantPuertas;
    }

    @Override
    public void realizarDiagnostico() {
        System.out.println("Diagnostico AUTO: Revisando motor, frenos y tiene ==>" + cantPuertas + " puertas" );
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Auto ("+ cantPuertas + ")";
    }
}
