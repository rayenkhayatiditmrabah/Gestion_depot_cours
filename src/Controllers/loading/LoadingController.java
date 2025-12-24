package Controllers.loading;


import java.io.IOException;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
public class LoadingController {
	
	@FXML
    private Button startButton;

    @FXML
    private VBox rootVBox; // ← Assurez-vous d'ajouter fx:id="rootVBox" dans le VBox du FXML

    @FXML
    private void goToAuth() {
        // Créer une animation fade-out
        FadeTransition fadeOut = new FadeTransition(Duration.seconds(3), rootVBox);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        // Après la fin de l'animation, charger auth.fxml
        fadeOut.setOnFinished(event -> {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/JavaFx/auth.fxml"));
                Stage stage = (Stage) startButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        fadeOut.play(); // lancer l'animation
    }

}
