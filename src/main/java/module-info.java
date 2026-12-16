module com.example.examenjavatelescopios {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.examenjavatelescopios to javafx.fxml;
    exports com.example.examenjavatelescopios;
}