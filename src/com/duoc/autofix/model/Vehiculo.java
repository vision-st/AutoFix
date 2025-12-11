package com.duoc.autofix.model;

public abstract class Vehiculo implements Diagnosticable {

    protected String patente;
    protected String marca;
    protected String modelo;

    public Vehiculo(String patente, String marca, String modelo){
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getPatente() { return patente; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    @Override
    public String toString(){
        return "Vehiculo:: " + patente + " || " + marca + " || " + modelo;
    }
}
