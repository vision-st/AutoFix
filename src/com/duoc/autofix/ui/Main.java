package com.duoc.autofix.ui;

import com.duoc.autofix.model.Auto;
import com.duoc.autofix.model.Diagnosticable;
import com.duoc.autofix.model.Taller;

public class Main {

    public static void main(String[]args){
        System.out.println("Iniciar el sistema autofix");
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
    }


}
