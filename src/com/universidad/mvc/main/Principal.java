package com.universidad.mvc.main;
import com.universidad.mvc.model.ModeloMensaje;
import com.universidad.mvc.view.VistaVentana;
import com.universidad.mvc.controller.ControladorVentana;

public class Principal {    
    public static void main(String[] args) {        
        ModeloMensaje modelo = new ModeloMensaje();        
        VistaVentana vista = new VistaVentana();        
        new ControladorVentana(modelo, vista);    
    }
}