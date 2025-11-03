package org.example.pruebajavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SumaApplication extends Application {
    @Override
    public void start(Stage stage)  {
        try {
            //Cargo la vista
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));


            //Cargo el scene con la vista del xml
            Scene scene = new Scene(fxmlLoader.load(), 320, 240);
            stage.setTitle("CalculadoraDapanix");

            //Muestro la scene
            stage.setScene(scene);
            stage.show();

        }
        //Manejo errores con excepción de ficheros
        catch(IOException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void main(String[] args) {
        launch();
    }
}