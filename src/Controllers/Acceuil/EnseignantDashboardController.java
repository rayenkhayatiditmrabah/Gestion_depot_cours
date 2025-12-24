package Controllers.Acceuil;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class EnseignantDashboardController {

    @FXML
    private VBox sidebar;

    @FXML
    private StackPane contentPane;

    // Méthode pour gérer le style actif du menu
    private void setActive(Node clickedNode) {
        for (Node node : sidebar.getChildren()) {
            if (node instanceof VBox) {
                for (Node child : ((VBox) node).getChildren()) {
                    child.getStyleClass().remove("active");
                }
            }
        }
        if (!(clickedNode instanceof HBox)) {
            clickedNode = clickedNode.getParent();
        }
        clickedNode.getStyleClass().add("active");
    }

    // ------------------- Méthodes du sidebar -------------------

    @FXML
    private void showGestionCours(MouseEvent event) {
        loadView("/JavaFx/GestionCours.fxml");
        setActive((Node) event.getTarget());
    }

    @FXML
    private void showGestionEspacesRemise(MouseEvent event) {
        loadView("/JavaFx/GestionEspacesRemise.fxml");
        setActive((Node) event.getTarget());
    }

    @FXML
    private void showConsultationRemises(MouseEvent event) {
        loadView("/JavaFx/ConsultationRemises.fxml");
        setActive((Node) event.getTarget());
    }

    @FXML
    private void showMessagerie(MouseEvent event) {
        loadView("/JavaFx/Messagerie.fxml");
        setActive((Node) event.getTarget());
    }

    @FXML
    private void showProfil(MouseEvent event) {
        loadView("/JavaFx/Profil.fxml");
        setActive((Node) event.getTarget());
    }

    @FXML
    private void deconnexion(MouseEvent event) {
        System.out.println("Déconnexion...");
        // TODO: ajouter la logique de retour à la page login
    }

    // Méthode utilitaire pour charger les vues dans contentPane
    private void loadView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentPane.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
