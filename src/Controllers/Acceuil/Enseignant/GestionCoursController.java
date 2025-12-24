package Controllers.Acceuil.Enseignant;

import Entities.Cours;
import base_de_donnees.Connexion;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.sql.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class GestionCoursController {

    @FXML
    private TextField txtTitre;

    @FXML
    private TextField txtFichier;

    @FXML
    private ComboBox<String> cmbTypeCours;

    @FXML
    private DatePicker dpDeadline;

    @FXML
    private TableView<Cours> tblCours;

    @FXML
    private TableColumn<Cours, Long> colId;

    @FXML
    private TableColumn<Cours, String> colTitre;

    @FXML
    private TableColumn<Cours, String> colFichier;

    @FXML
    private TableColumn<Cours, String> colType;

    @FXML
    private TableColumn<Cours, LocalDate> colDeadline;

    private Connection conn;

    private ObservableList<Cours> coursList = FXCollections.observableArrayList();

    // Remplacer par l'ID de l'enseignant connecté
    private Long enseignantId = 1L;

    public void initialize() {
        conn = Connexion.getConnection();

        // Initialiser ComboBox
        cmbTypeCours.getItems().addAll("Cours", "TP", "TD", "Examen");

        // Initialiser colonnes TableView
        colId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdCours()));
        colTitre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitre()));
        colFichier.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFichier()));
        colType.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTypeCours()));
        colDeadline.setCellValueFactory(data -> {
            Date d = data.getValue().getDeadline();
            if (d != null) {
                LocalDate localDate = d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                return new SimpleObjectProperty<>(localDate);
            } else {
                return new SimpleObjectProperty<>(null);
            }
        });

        // Charger les cours depuis la BD
        loadCours();
    }

    @FXML
    private void choisirFichier() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choisir un fichier");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PDF", "*.pdf"),
                new FileChooser.ExtensionFilter("Word", "*.docx"),
                new FileChooser.ExtensionFilter("Tous fichiers", "*.*")
        );

        File file = fileChooser.showOpenDialog(txtFichier.getScene().getWindow());
        if (file != null) {
            txtFichier.setText(file.getAbsolutePath());
        }
    }

    @FXML
    private void ajouterCours() {
        String titre = txtTitre.getText();
        String fichier = txtFichier.getText();
        String type = cmbTypeCours.getValue();
        LocalDate deadline = dpDeadline.getValue();

        if (titre.isEmpty() || fichier.isEmpty() || type == null) {
            showAlert("Erreur", "Veuillez remplir tous les champs !");
            return;
        }

        try {
            String sql = "INSERT INTO cours (titre, fichier, type_cours, date_creation, deadline, enseignant_id, matiere_id) VALUES (?, ?, ?, CURRENT_DATE, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, titre);
            pst.setString(2, fichier);
            pst.setString(3, type);
            pst.setDate(4, deadline != null ? java.sql.Date.valueOf(deadline) : null);
            pst.setLong(5, enseignantId); // ID de l'enseignant
            pst.setLong(6, 1); // ID d'une matière par défaut (à adapter)
            pst.executeUpdate();
            showAlert("Succès", "Cours ajouté avec succès !");
            clearForm();
            loadCours();
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ajouter le cours !");
        }
    }

    @FXML
    private void modifierCours() {
        Cours selected = tblCours.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un cours !");
            return;
        }

        String titre = txtTitre.getText();
        String fichier = txtFichier.getText();
        String type = cmbTypeCours.getValue();
        LocalDate deadline = dpDeadline.getValue();

        try {
            String sql = "UPDATE cours SET titre=?, fichier=?, type_cours=?, deadline=? WHERE id_cours=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, titre);
            pst.setString(2, fichier);
            pst.setString(3, type);
            pst.setDate(4, deadline != null ? java.sql.Date.valueOf(deadline) : null);
            pst.setLong(5, selected.getIdCours());
            pst.executeUpdate();
            showAlert("Succès", "Cours modifié avec succès !");
            clearForm();
            loadCours();
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de modifier le cours !");
        }
    }

    @FXML
    private void supprimerCours() {
        Cours selected = tblCours.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un cours !");
            return;
        }

        try {
            String sql = "DELETE FROM cours WHERE id_cours=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, selected.getIdCours());
            pst.executeUpdate();
            showAlert("Succès", "Cours supprimé !");
            loadCours();
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de supprimer le cours !");
        }
    }

    private void loadCours() {
        coursList.clear();
        try {
            String sql = "SELECT * FROM cours WHERE enseignant_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, enseignantId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Cours c = new Cours();
                c.setIdCours(rs.getLong("id_cours"));
                c.setTitre(rs.getString("titre"));
                c.setFichier(rs.getString("fichier"));
                c.setTypeCours(rs.getString("type_cours"));
                c.setDateCreation(rs.getDate("date_creation"));
                c.setDeadline(rs.getDate("deadline"));
                coursList.add(c);
            }

            tblCours.setItems(coursList);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger les cours !");
        }
    }

    private void clearForm() {
        txtTitre.clear();
        txtFichier.clear();
        cmbTypeCours.setValue(null);
        dpDeadline.setValue(null);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
