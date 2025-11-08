package Main;

import java.sql.Connection;

import base_de_donnees.Connexion;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.application.Application;


public class Main extends Application {
	
	public static void main(String[] args) {
        // Connexion à la base de données
        Connection conn = Connexion.getConnecton();
        if (conn != null) {
            System.out.println("Connexion au serveur MySQL réussie !");
        } else {
            System.out.println("Impossible de se connecter à MySQL.");
        }

        launch(args);
    }
	
	


	




	public void start(Stage primaryStage) throws Exception {
	    // Charger le fichier FXML
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/JavaFx/auth.fxml"));
	    Parent root = loader.load();
	
	    // Créer la scène
	    Scene scene = new Scene(root);
	
	    // Configurer la fenêtre
	    primaryStage.setTitle("Mon application JavaFX");
	    primaryStage.setScene(scene);
	    primaryStage.show();
	}
}
