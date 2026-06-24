package com.learning.java.chapter7.JavaFX;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {
    @Override
    public void start(Stage stage) {
        Button button = new Button("Click Me");
        button.setOnAction(e -> System.out.println("Clicked!"));
        VBox root = new VBox(button);
        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("JavaFX Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}