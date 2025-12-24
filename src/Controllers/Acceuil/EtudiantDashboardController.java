package Controllers.Acceuil;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class EtudiantDashboardController {

    @FXML
    private StackPane contentPane;

    /* ================= PROFIL ================= */
    @FXML
    private void showProfil() {
        loadPage("EtudiantProfil.fxml");
    }

    /* ================= COURS ================= */
    @FXML
    private void showCours() {
        loadPage("EtudiantCours.fxml");
    }

    @FXML
    private void showTelechargement() {
        loadPage("EtudiantTelechargement.fxml");
    }

    /* ================= TRAVAUX ================= */
    @FXML
    private void showDepotTravail() {
        loadPage("EtudiantDepotTravail.fxml");
    }

    @FXML
    private void showMesTravaux() {
        loadPage("EtudiantMesTravaux.fxml");
    }

    /* ================= DEADLINES ================= */
    @FXML
    private void showDeadlines() {
        loadPage("EtudiantDeadlines.fxml");
    }

    /* ================= UTIL ================= */
    private void loadPage(String fxml) {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/JavaFx/DashboardEtudiant/" + fxml)
            );
            contentPane.getChildren().setAll(root);
        } catch (IOException e) {
            System.err.println("Erreur chargement : " + fxml);
            e.printStackTrace();
        }
    }
}
