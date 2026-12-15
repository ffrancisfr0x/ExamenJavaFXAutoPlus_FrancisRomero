package org.example.examenjavafxautoplus;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    /** Muestra la ventana principal de AutoPlus. */
    @Override
    public void start(Stage stage) throws IOException {
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }
}
