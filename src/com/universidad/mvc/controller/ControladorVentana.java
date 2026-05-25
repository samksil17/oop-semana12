package com.universidad.mvc.controller;
import com.universidad.mvc.model.ModeloMensaje;
import com.universidad.mvc.view.VistaVentana;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorVentana {    
    private ModeloMensaje modelo;    
    private VistaVentana vista;

    public ControladorVentana(ModeloMensaje modelo, VistaVentana vista) {        
        this.modelo = modelo;        
        this.vista = vista;

        this.vista.getBoton1().addActionListener(new ActionListener() {            
            @Override
            public void actionPerformed(ActionEvent e) {                
                modelo.setMensaje("Opción 1 seleccionada");                
                vista.setLabelMensaje(modelo.getMensaje());
            }        
        });

        this.vista.getBoton2().addActionListener(new ActionListener() {            
            @Override
            public void actionPerformed(ActionEvent e) {                
                modelo.setMensaje("Opción 2 seleccionada");                
                vista.setLabelMensaje(modelo.getMensaje());
            }        
        });    
    }
}