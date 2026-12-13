package com.ru.vsu.cs.cg26.hudyakov_v_a.bezierfxapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BezierApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("mainwindow.fxml"));
        stage.setTitle("Кривые Безье — вариант 11");
        stage.setScene(new Scene(loader.load(), 800, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
