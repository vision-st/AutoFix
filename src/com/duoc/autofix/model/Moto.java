package com.duoc.autofix.model;

public class Moto extends Vehiculo {

    private int cilinbrada;

    public Moto(String patente, String marca, String modelo, int cilinbrada) {
        super(patente, marca, modelo);
        this.cilinbrada = cilinbrada;
    }

    @Override
    public void realizarDiagnostico() {
        System.out.println("Diagnostico MOTO: Revisando cadena, frenos y tiene ==>" + cilinbrada + " cilindrada" );
    }

    @Override
    public String toString() {
        return super.toString() + "Moto{" +
                "cilinbrada=" + cilinbrada +
                '}';
    }
}
