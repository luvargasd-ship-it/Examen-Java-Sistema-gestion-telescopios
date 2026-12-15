module com.example.examenjavatelescopios {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.examenjavatelescopios to javafx.fxml;
    exports com.example.examenjavatelescopios;
}