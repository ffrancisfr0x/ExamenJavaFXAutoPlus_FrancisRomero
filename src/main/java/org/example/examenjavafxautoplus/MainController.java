package org.example.examenjavafxautoplus;

import javafx.fxml.FXML;

import java.io.IOException;

public class MainController {
    /** Abre la pantalla para dar de alta un vehículo. */
    @FXML
    private void onAltaClick() throws IOException {
        SceneNavigator.navigateTo("alta-view.fxml", "Alta de vehículo");
    }

    /** Abre la pantalla de ficha del vehículo. */
    @FXML
    private void onFichaClick() throws IOException {
        SceneNavigator.navigateTo("ficha-view.fxml", "Ficha del vehículo");
    }
}
