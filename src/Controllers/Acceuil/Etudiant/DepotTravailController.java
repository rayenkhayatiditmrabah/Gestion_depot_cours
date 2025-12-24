package Controllers.Acceuil.Etudiant;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import Entities.Cours;
import base_de_donnees.Connexion;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class DepotTravailController implements Initializable {

    @FXML
    private ComboBox<Cours> tpComboBox;

    @FXML
    private Button choisirFichierBtn;

    @FXML
    private Button envoyerBtn;

    private File fichierSelectionne;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("DepotTravailController chargé");

        // Charger les TPs depuis la base
        loadTPs();

        // Bouton Choisir un fichier
        choisirFichierBtn.setOnAction(event -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Sélectionner le fichier à déposer");
            fichierSelectionne = fileChooser.showOpenDialog(new Stage());
            if (fichierSelectionne != null) {
                System.out.println("Fichier sélectionné : " + fichierSelectionne.getName());
            }
        });

        // Bouton Envoyer
        envoyerBtn.setOnAction(event -> {
            Cours tpSelectionne = tpComboBox.getSelectionModel().getSelectedItem();
            if (tpSelectionne == null) {
                System.out.println("Veuillez sélectionner un TP !");
                return;
            }
            if (fichierSelectionne == null) {
                System.out.println("Veuillez choisir un fichier !");
                return;
            }
            deposerTravail(tpSelectionne, fichierSelectionne);
        });
    }

    private void loadTPs() {
        List<Cours> tps = new ArrayList<>();
        String query = "SELECT id_cours, titre FROM cours WHERE type_cours = 'TP'";

        try {
            Connection con = Connexion.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Cours c = new Cours();
                c.setIdCours(rs.getLong("id_cours"));
                c.setTitre(rs.getString("titre"));
                tps.add(c);
            }

            tpComboBox.getItems().addAll(tps);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void deposerTravail(Cours tp, File fichier) {
        try {
            // Dossier local où stocker les dépôts
            String destinationPath = "C:/DepotTravaux/" + fichier.getName();
            Files.copy(fichier.toPath(), Paths.get(destinationPath));

            // Enregistrement dans la table espace_remise
            String query = "INSERT INTO espace_remise (cours_id, fichier, date_depot, etudiant_id) VALUES (" +
                    tp.getIdCours() + ", '" +
                    fichier.getName() + "', NOW(), 1)"; // Remplacer 1 par l'ID étudiant actuel

            Connection con = Connexion.getConnection();
            Statement stmt = con.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Travail déposé avec succès !");

        } catch (IOException | SQLException e) {
            e.printStackTrace();
            System.out.println("Erreur lors du dépôt du travail !");
        }
    }

    @Override
    public String toString() {
        // Pour afficher le titre du TP dans la ComboBox
        return tpComboBox.getSelectionModel().getSelectedItem() != null ?
                tpComboBox.getSelectionModel().getSelectedItem().getTitre() : "";
    }
}
