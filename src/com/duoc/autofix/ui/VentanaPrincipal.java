package com.duoc.autofix.ui;

import com.duoc.autofix.model.Auto;
import com.duoc.autofix.model.Diagnosticable;
import com.duoc.autofix.model.Moto;
import com.duoc.autofix.model.Taller;

import javax.sql.RowSetListener;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    //componentes
    private JTextField txtPatente, txtMarca, txtModelo, txtExtra;
    private JComboBox<String> cbTipo;
    private JTextArea txtAreaLog;
    private JButton btnIngresar;

    private Taller taller;

    public VentanaPrincipal(){
        taller = new Taller();
        setTitle("SISTEMA AUTOFIX");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        initComponentes();
    }

    private void initComponentes(){
        JLabel lblPatente = new JLabel("Patente");
        lblPatente.setBounds(20,20,80,25);
        add(lblPatente);

        JLabel lblMarca = new JLabel("Marca");
        lblMarca.setBounds(20,60,80,25);
        add(lblMarca);

        JLabel lblModelo = new JLabel("Modelo");
        lblModelo.setBounds(20,100,80,25);
        add(lblModelo);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(250,20,80,25);
        add(lblTipo);

        JLabel lblExtra = new JLabel("Dato Extra");
        lblExtra.setBounds(250,60,80,25);
        add(lblExtra);

        JLabel lblNota = new JLabel("Puertas para auto / CC para moto");
        lblNota.setBounds(250,60,80,25);
        add(lblNota);

        txtPatente = new JTextField();
        txtPatente.setBounds(80,20,120,25);
        add(txtPatente);

        txtMarca = new JTextField();
        txtMarca.setBounds(80,60,120,25);
        add(txtMarca);

        txtModelo = new JTextField();
        txtModelo.setBounds(80,100,120,25);
        add(txtModelo);

        String[] tipos = {"Auto", "Moto"};
        cbTipo = new JComboBox<>(tipos);
        cbTipo.setBounds(300, 20, 120, 25);
        add(cbTipo);

        txtExtra = new JTextField();
        txtExtra.setBounds(300, 60, 120, 25);
        add(txtExtra);

        //Boton
        btnIngresar = new JButton("Ingresar al taller");
        btnIngresar.setBounds(20,150,400,30);
        add(btnIngresar);

        //textArea
        txtAreaLog = new JTextArea();
        txtAreaLog.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtAreaLog);
        scroll.setBounds(20,200,440,230);
        add(scroll);


        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarVehiculo();
            }
        });

    }

    private void guardarVehiculo() {
        try {
            String patente = txtPatente.getText();
            String marca = txtMarca.getText();
            String modelo = txtModelo.getText();
            String tipo = (String) cbTipo.getSelectedItem();
            int extra = Integer.parseInt(txtExtra.getText());

            Diagnosticable nuevoVehiculo;

            if (tipo.equals("Auto")) {
                nuevoVehiculo = new Auto(patente, marca, modelo, extra);
            } else {
                nuevoVehiculo = new Moto(patente, marca, modelo, extra);
            }

            taller.agregarVehiculo(nuevoVehiculo);

            actualizarLog();

            txtPatente.setText("");
            txtMarca.setText("");
            txtModelo.setText("");
            txtExtra.setText("");

            JOptionPane.showMessageDialog(this, "Vehiculo ingresado correctamente");
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "El dato extra debe ser numerico", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarLog(){
        String listado = taller.listarVehiculos();
        int cantidadMotos = taller.contarMotos();

        txtAreaLog.setText("----VEHICULOS EN EL TALLER");
        txtAreaLog.append("Motos actuales: " + cantidadMotos + "\n\n");
        txtAreaLog.append(listado);
    }

}
