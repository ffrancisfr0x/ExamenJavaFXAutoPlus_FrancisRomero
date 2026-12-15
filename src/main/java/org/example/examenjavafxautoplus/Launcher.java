package org.example.examenjavafxautoplus;

import javafx.application.Application;

/** Punto de entrada para iniciar la interfaz JavaFX de AutoPlus. */
public class Launcher {
    /** Inicia la aplicación JavaFX. */
    public static void main(String[] args) {
        // Se lanza MainApplication para separar el main de la clase JavaFX.
        Application.launch(MainApplication.class, args);
    }
}
