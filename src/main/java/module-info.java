module com.example.examenjavatelescopios {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.examenjavatelescopios to javafx.fxml;
    opens com.example.examenjavatelescopios.controller to javafx.fxml;
    opens com.example.examenjavatelescopios.model to javafx.base;

    exports com.example.examenjavatelescopios;
    exports com.example.examenjavatelescopios.controller;
}