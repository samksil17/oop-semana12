package com.universidad.mvc.view;

import javax.swing.*;
import java.awt.*;

public class VistaVentana extends JFrame {    
    private JLabel labelMensaje;    
    private JButton boton1, boton2;

    public VistaVentana() {        
        setTitle("Semana 12 - MVC con Java Swing");        
        setSize(400, 200);        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);        
        setLayout(new FlowLayout());
                
        labelMensaje = new JLabel("Mensaje: ");        
        labelMensaje.setFont(new Font("Arial", Font.BOLD, 14));        
        boton1 = new JButton("Opción 1");        
        boton2 = new JButton("Opción 2");                

        add(labelMensaje);        
        add(boton1);        
        add(boton2);                

        setLocationRelativeTo(null); 
        setVisible(true);    
    }        

    public void setLabelMensaje(String texto) {        
        labelMensaje.setText("Mensaje: " + texto);
    }        

    public JButton getBoton1() { return boton1; }
    public JButton getBoton2() { return boton2; }
}