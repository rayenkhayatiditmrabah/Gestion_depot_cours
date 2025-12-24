package Controllers.Acceuil.Etudiant;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.beans.property.SimpleStringProperty;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import Entities.Cours;
import base_de_donnees.Connexion;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class TelechargementController implements Initializable {

    @FXML
    private TableView<Cours> tableView;

    @FXML
    private TableColumn<Cours, String> coursCol;

    @FXML
    private TableColumn<Cours, String> fichierCol;

    @FXML
    private TableColumn<Cours, String> dateCol;

    private ObservableList<Cours> coursList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Configurer les colonnes
        coursCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getTitre())
        );

        fichierCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getFichier())
        );

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        dateCol.setCellValueFactory(cellData -> {
            if (cellData.getValue().getDateCreation() != null) {
                return new SimpleStringProperty(sdf.format(cellData.getValue().getDateCreation()));
            } else {
                return new SimpleStringProperty("");
            }
        });

        // Charger les fichiers depuis la base
        loadTelechargements();

        // Ajouter le clic sur une ligne pour télécharger
        tableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Double-clic
                Cours selected = tableView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    telechargerFichier(selected.getFichier());
                }
            }
        });
    }

    private void loadTelechargements() {
        coursList.clear();

        String query = "SELECT c.id_cours, c.titre, c.fichier, c.date_creation FROM cours c";

        try {
            Connection con = Connexion.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Cours c = new Cours();
                c.setIdCours(rs.getLong("id_cours"));
                c.setTitre(rs.getString("titre"));
                c.setFichier(rs.getString("fichier"));
                c.setDateCreation(rs.getDate("date_creation"));

                coursList.add(c);
            }

            tableView.setItems(coursList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void telechargerFichier(String fichierNom) {
        try {
            // Dossier source où sont stockés les fichiers sur le serveur ou projet
            String sourcePath = "C:/DepotCours/" + fichierNom;

            File sourceFile = new File(sourcePath);
            if (!sourceFile.exists()) {
                showAlert(AlertType.ERROR, "Erreur", "Le fichier n'existe pas !");
                return;
            }

            // Choisir le dossier de destination
            DirectoryChooser directoryChooser = new DirectoryChooser();
            directoryChooser.setTitle("Choisir le dossier de destination");
            File selectedDir = directoryChooser.showDialog(new Stage());
            if (selectedDir == null) {
                return; // Annulé
            }

            // Copier le fichier
            Files.copy(Paths.get(sourceFile.getAbsolutePath()),
                       Paths.get(selectedDir.getAbsolutePath(), fichierNom));

            showAlert(AlertType.INFORMATION, "Succès", "Fichier téléchargé avec succès !");

        } catch (IOException e) {
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Erreur", "Impossible de télécharger le fichier !");
        }
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
