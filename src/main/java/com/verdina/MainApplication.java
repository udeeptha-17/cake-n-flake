package com.verdina;

import com.verdina.config.DatabaseInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        DatabaseInitializer.initialize();

        FXMLLoader loader =
                new FXMLLoader(
                        getClass()
                                .getResource("/fxml/dashboard.fxml"));

        Scene scene = new Scene(loader.load());

        stage.setTitle("Cake POS");

        stage.setScene(scene);

        stage.setMaximized(true);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}