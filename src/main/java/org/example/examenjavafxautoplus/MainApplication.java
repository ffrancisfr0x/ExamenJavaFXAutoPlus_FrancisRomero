package org.example.examenjavafxautoplus;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

/** Configura la ventana inicial y muestra el listado principal. */
public class MainApplication extends Application {
    /** Muestra la ventana principal de AutoPlus. */
    @Override
    public void start(Stage stage) throws IOException {
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateTo("main-view.fxml", "AutoPlus");
    }
}
