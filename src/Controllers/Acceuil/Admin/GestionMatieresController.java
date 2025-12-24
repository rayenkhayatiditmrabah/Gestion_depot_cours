package Controllers.Acceuil.Admin;

import Entities.Matiere;
import base_de_donnees.Connexion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.scene.control.TextInputDialog;
import java.util.ResourceBundle;

public class GestionMatieresController implements Initializable {

    @FXML private TableView<Matiere> tableMatieres;
    @FXML private TableColumn<Matiere, Long> idColumn;
    @FXML private TableColumn<Matiere, String> nomColumn;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Lier les colonnes aux propriétés de Matiere
        idColumn.setCellValueFactory(new PropertyValueFactory<>("idMatiere"));
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nom"));

        // Charger les matières depuis la base
        loadMatieres();
    }

    private void loadMatieres() {
        ObservableList<Matiere> matieres = FXCollections.observableArrayList();

        try (Connection conn = Connexion.getConnection()) {

            // Requête SQL avec alias pour correspondre à l'entité
            String sql = "SELECT id_matiere AS idMatiere, nom FROM matiere";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                matieres.add(new Matiere(
                        rs.getLong("idMatiere"),
                        rs.getString("nom")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        tableMatieres.setItems(matieres);
    }
  @FXML
private void handleAjouterMatiere() {
    // Boîte de dialogue pour entrer le nom de la matière
    TextInputDialog dialog = new TextInputDialog();
    dialog.setTitle("Ajouter Matière");
    dialog.setHeaderText(null);
    dialog.setContentText("Nom de la matière :");

    dialog.showAndWait().ifPresent(nom -> {
        nom = nom.trim();
        if (!nom.isEmpty()) {
            // Insérer dans la base
            String sql = "INSERT INTO matiere (nom) VALUES (?)";
            try (Connection conn = Connexion.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nom);
                ps.executeUpdate();
                // Recharger le tableau
                loadMatieres();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    });
}

@FXML
private void handleSupprimerMatiere() {
    // Récupérer la matière sélectionnée
    Matiere selected = tableMatieres.getSelectionModel().getSelectedItem();
    if (selected == null) {
        System.out.println("Veuillez sélectionner une matière à supprimer !");
        return;
    }

    // Supprimer de la base
    String sql = "DELETE FROM matiere WHERE id_matiere = ?";
    try (Connection conn = Connexion.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setLong(1, selected.getIdMatiere());
        ps.executeUpdate();
        // Recharger le tableau
        loadMatieres();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
