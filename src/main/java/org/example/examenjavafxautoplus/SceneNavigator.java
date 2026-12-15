package org.example.examenjavafxautoplus;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/** Centraliza la carga de las vistas y el uso de la ventana principal. */
public class SceneNavigator {
    private static Stage stage;

    private SceneNavigator() {
    }

    /** Configura la ventana que compartirán todas las vistas. */
    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
        URL logo = SceneNavigator.class.getResource("/Logo.png");
        if (logo == null) {
            throw new IllegalStateException("No se encontró el icono: Logo.png");
        }
        // Se configura aquí para que el icono se conserve al cambiar de vista.
        stage.getIcons().setAll(new Image(logo.toExternalForm(), 64, 64, true, true));
    }

    /** Carga una vista y devuelve su controlador para poder pasarle datos. */
    public static <T> T navigateTo(String fxml, String titulo) throws IOException {
        if (stage == null) {
            throw new IllegalStateException("La ventana principal todavía no se ha configurado.");
        }

        URL recurso = SceneNavigator.class.getResource(fxml);
        if (recurso == null) {
            throw new IOException("No se encontró la vista: " + fxml);
        }

        FXMLLoader loader = new FXMLLoader(recurso);
        Scene scene = new Scene(loader.load());
        stage.setTitle(titulo);
        stage.setScene(scene);
        stage.show();
        return loader.getController();
    }
}
