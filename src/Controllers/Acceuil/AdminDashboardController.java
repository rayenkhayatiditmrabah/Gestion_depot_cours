package Controllers.Acceuil;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.StackPane;
import javafx.scene.Parent;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminDashboardController implements Initializable {

    @FXML
    private StackPane contentPane;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Charger une page par défaut (par exemple gestion des utilisateurs)
        showUtilisateurs();
        System.out.println("AdminDashboardController chargé");
    }

    /* =======================
       Méthode utilitaire
       ======================= */
    private void loadPage(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent page = loader.load();

            contentPane.getChildren().clear();
            contentPane.getChildren().add(page);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur de chargement : " + fxmlPath);
        }
    }

    /* =======================
       Actions du menu admin
       ======================= */

    @FXML
    private void showUtilisateurs() {
        loadPage("/JavaFx/DashboardAdmin/GestionUtilisateurs.fxml");
    }

    @FXML
    private void showMatieres() {
        loadPage("/JavaFx/DashboardAdmin/GestionMatieres.fxml");
    }

    @FXML
    private void showCours() {
        loadPage("/JavaFx/DashboardAdmin/GestionCours.fxml");
    }

    @FXML
    private void showEspacesRemise() {
        loadPage("/JavaFx/DashboardAdmin/EspacesRemise.fxml");
    }

    @FXML
    private void showMessages() {
        loadPage("/JavaFx/DashboardAdmin/Messages.fxml");
    }

    @FXML
    private void logout() {
        try {
            // Charger la page de login
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/Login.fxml"));
            Parent root = loader.load();

            contentPane.getScene().setRoot(root);
            System.out.println("Déconnexion réussie");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
