package com.example.examenjavatelescopios;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TelescopioApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TelescopioApp.class.getResource("telescopio-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 520, 480);
        stage.setTitle("Sistema de Gestión de Telescopios Astronómicos");
        stage.setScene(scene);
        stage.show();
    }
}
