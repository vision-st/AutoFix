package com.duoc.autofix.model;

import java.util.ArrayList;

public class Taller {

    //lista polimorfica
    private ArrayList<Diagnosticable> listaVehiculos;

    public Taller(){
        this.listaVehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Diagnosticable vehiculo){
        listaVehiculos.add(vehiculo);
        vehiculo.realizarDiagnostico();
    }

    public String listarVehiculos(){
        String salida = "";
        for(Diagnosticable vehiculo : listaVehiculos){
            salida += vehiculo.toString() + "\n";
        }
        return salida;
    }

    // uso de instanceof
    public int contarMotos(){
        int contador = 0;
        for(Diagnosticable vehiculo: listaVehiculos){
            if(vehiculo instanceof Moto){
                contador ++;
            }
        }
        return contador;
    }
}
