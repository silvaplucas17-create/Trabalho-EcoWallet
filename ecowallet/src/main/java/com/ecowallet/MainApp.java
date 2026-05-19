package com.ecowallet;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApp.class.getResource("/com.ecowallet/principal-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("EcoWallet - Seu Gerenciador Financeiro");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}