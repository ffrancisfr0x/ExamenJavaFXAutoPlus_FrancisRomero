module org.example.examenjavafxautoplus {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examenjavafxautoplus to javafx.fxml, javafx.base;
    exports org.example.examenjavafxautoplus;
}