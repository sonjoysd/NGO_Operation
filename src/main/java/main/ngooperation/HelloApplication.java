package main.ngooperation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/shafial_2411827/auditor/Paper_audit_findingView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("NGO Operations");
        stage.setScene(scene);
        stage.show();
    }
}
