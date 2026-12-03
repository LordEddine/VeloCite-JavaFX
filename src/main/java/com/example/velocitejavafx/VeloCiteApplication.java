package com.example.velocitejavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class VeloCiteApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException{
        FXMLLoader fxmlloader = new FXMLLoader(VeloCiteApplication.class.getResource("velocite-view.fxml"));
        Scene scene = new Scene(fxmlloader.load());
        stage.setScene(scene);

        stage.setTitle("VeloCite - Comptoir");
        stage.show();
    }

}
