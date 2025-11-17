package org.tunel13.tunel13;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("entrada.fxml"));
        Scene scene = new Scene(loader.load());   // <-- sin width/height
        stage.setTitle("Túnel del Terror · Tunel13");
        stage.setScene(scene);
        stage.sizeToScene();        // <-- ajusta a 1365x2048
        stage.setResizable(false);  // opcional: evita redimensionar
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}
