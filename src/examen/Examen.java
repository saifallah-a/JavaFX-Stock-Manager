package examen;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Examen extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        // Charge l'interface visuelle FXML
        Parent root = FXMLLoader.load(getClass().getResource("FXMLDocument.fxml"));
        
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        stage.setTitle("Examen TP - Base CRUD");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
} 