package Controllers.Acceuil.Enseignant;

import Entities.Remise;
import base_de_donnees.Connexion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.*;
import java.time.LocalDate;

public class ConsultationRemisesController {

    @FXML
    private TableView<Remise> tblRemises;
    @FXML
    private TableColumn<Remise, Long> colId;
    @FXML
    private TableColumn<Remise, String> colEtudiant;
    @FXML
    private TableColumn<Remise, String> colCours;
    @FXML
    private TableColumn<Remise, String> colFichier;
    @FXML
    private TableColumn<Remise, LocalDate> colDateRemise;
    @FXML
    private TableColumn<Remise, Double> colNote;
    @FXML
    private TextField txtNote;  // Assure-toi qu’il est dans le FXML

    private Connection conn;
    private final ObservableList<Remise> remiseList = FXCollections.observableArrayList();
    private final Long enseignantId = 1L; // ID enseignant temporaire

    @FXML
    public void initialize() {
        conn = Connexion.getConnection();
        System.out.println("✅ Connexion établie !");

        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getId()));
        colEtudiant.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEtudiant()));
        colCours.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCours()));
        colFichier.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFichier()));
        colDateRemise.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDateRemise()));
        colNote.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getNote()));

        tblRemises.setItems(remiseList);
        chargerRemises();
    }

    @FXML
    private void chargerRemises() {
        remiseList.clear();
        String sql =
            "SELECT r.id, CONCAT(u.firstName, ' ', u.lastName) AS etudiant, " +
            "c.titre AS cours, r.fichier, r.date_remise, r.note " +
            "FROM remise r " +
            "JOIN etudiant e ON r.etudiant_id = e.idEtudiant " +
            "JOIN utilisateur u ON e.idEtudiant = u.id " +
            "JOIN cours c ON r.cours_id = c.id_cours " +
            "WHERE c.enseignant_id = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setLong(1, enseignantId);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Remise r = new Remise();
                r.setId(rs.getLong("id"));
                r.setEtudiant(rs.getString("etudiant"));
                r.setCours(rs.getString("cours"));
                r.setFichier(rs.getString("fichier"));
                Date date = rs.getDate("date_remise");
                if (date != null) r.setDateRemise(date.toLocalDate());
                r.setNote(rs.getObject("note") != null ? rs.getDouble("note") : null);
                remiseList.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les remises");
        }
    }

    @FXML
    private void attribuerNote() {
        Remise selected = tblRemises.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Erreur", "Veuillez sélectionner une remise !"); return; }

        try {
            double note = Double.parseDouble(txtNote.getText());
            String sql = "UPDATE remise SET note=? WHERE id=?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setDouble(1, note);
                pst.setLong(2, selected.getId());
                pst.executeUpdate();
            }
            selected.setNote(note);
            tblRemises.refresh();
            showAlert("Succès", "Note attribuée !");
        } catch (NumberFormatException e) {
            showAlert("Erreur", "La note doit être un nombre !");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'attribuer la note !");
        }
    }

    @FXML
    private void telechargerFichier() {
        Remise selected = tblRemises.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Erreur", "Veuillez sélectionner une remise !"); return; }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialFileName(selected.getFichier());
        File file = fileChooser.showSaveDialog(tblRemises.getScene().getWindow());
        if (file != null) {
            try {
                File sourceFile = new File(selected.getFichier());
                try (InputStream in = new java.io.FileInputStream(sourceFile);
                     FileOutputStream out = new FileOutputStream(file)) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = in.read(buffer)) > 0) {
                        out.write(buffer, 0, length);
                    }
                }
                showAlert("Succès", "Fichier téléchargé !");
            } catch (Exception e) {
                e.printStackTrace();
                showAlert("Erreur", "Impossible de télécharger le fichier !");
            }
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
