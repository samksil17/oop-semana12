# semana12

## Problema a resolver
El objetivo de esta actividad es diseñar e implementar una ventana gráfica interactiva usando Java Swing. La interfaz debe contener dos botones ("Opción 1" y "Opción 2") y una etiqueta (JLabel). Al presionar el primer botón, la etiqueta debe cambiar su texto a "Opción 1 seleccionada", y al presionar el segundo, debe cambiar a "Opción 2 seleccionada". 

Para cumplir con los requisitos de la materia, la solución se estructuró separando el código en tres capas independientes aplicando el patrón de diseño Modelo-Vista-Controlador (MVC):

* **Model (`ModeloMensaje.java`):** Guarda el estado del mensaje de texto.
* **View (`VistaVentana.java`):** Construye la ventana con los botones y la etiqueta.
* **Controller (`ControladorVentana.java`):** Captura los clics de los botones y actualiza la etiqueta con los datos del modelo.
* **Main (`Principal.java`):** Arranca la aplicación conectando las tres partes.

## Instrucciones de ejecución (Consola)
Para compilar y correr el proyecto desde la terminal parado en la raíz de la carpeta, usa estos comandos:

1. **Compilar:**
   ```bash
   javac src/com/universidad/mvc/model/ModeloMensaje.java src/com/universidad/mvc/view/VistaVentana.java src/com/universidad/mvc/controller/ControladorVentana.java src/com/universidad/mvc/main/Principal.java