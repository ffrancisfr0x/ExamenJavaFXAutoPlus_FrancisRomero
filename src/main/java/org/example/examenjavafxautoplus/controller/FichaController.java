package org.example.examenjavafxautoplus.controller;

import javafx.fxml.FXML;
import org.example.examenjavafxautoplus.SceneNavigator;

import java.io.IOException;

public class FichaController {
    /** Vuelve a la pantalla principal. */
    @FXML
    private void onVolverClick() throws IOException {
        SceneNavigator.navigateTo("main-view.fxml", "Gestión de vehículos");
    }
}
