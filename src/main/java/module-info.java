module org.example.examenjavafxautoplus {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examenjavafxautoplus.controller to javafx.fxml;
    opens org.example.examenjavafxautoplus.model to javafx.base;
    exports org.example.examenjavafxautoplus;
}