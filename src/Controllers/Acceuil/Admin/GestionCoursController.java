package Controllers.Acceuil.Admin;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

import Entities.Cours;
import Entities.Enseignant;
import Entities.Matiere;
import base_de_donnees.Connexion;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

public class GestionCoursController implements Initializable {

    @FXML
    private TableView<Cours> tableCours;
    @FXML
    private TableColumn<Cours, String> colTitre;
    @FXML
    private TableColumn<Cours, String> colType;
    @FXML
    private TableColumn<Cours, String> colFichier;
    @FXML
    private TableColumn<Cours, String> colDateCreation;
    @FXML
    private TableColumn<Cours, String> colDeadline;
    @FXML
    private TableColumn<Cours, String> colEnseignant;
    @FXML
    private TableColumn<Cours, String> colMatiere;

    private ObservableList<Cours> coursList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des colonnes
        colTitre.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("titre"));
        colType.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("typeCours"));
        colFichier.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("fichier"));

        colDateCreation.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getDateCreation() != null
                                ? new SimpleDateFormat("dd/MM/yyyy").format(data.getValue().getDateCreation())
                                : ""
                )
        );

        colDeadline.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getDeadline() != null
                                ? new SimpleDateFormat("dd/MM/yyyy").format(data.getValue().getDeadline())
                                : ""
                )
        );

        colEnseignant.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getEnseignant() != null
                                ? data.getValue().getEnseignant().getFirstName() + " " +
                                  data.getValue().getEnseignant().getLastName()
                                : ""
                )
        );

        colMatiere.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getMatiere() != null
                                ? data.getValue().getMatiere().getNom()
                                : ""
                )
        );

        // Charger les données
        loadCours();
    }

    private void loadCours() {
        coursList.clear();

        String query = """
            SELECT c.id_cours, c.titre, c.fichier, c.type_cours, c.date_creation, c.deadline,
                   u.id AS enseignant_id, u.firstName, u.lastName,
                   m.id_matiere, m.nom AS matiere_nom
            FROM cours c
            LEFT JOIN enseignant e ON c.enseignant_id = e.id
            LEFT JOIN utilisateur u ON e.id = u.id
            LEFT JOIN matiere m ON c.matiere_id = m.id_matiere
        """;

        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // Enseignant
                Enseignant enseignant = null;
                Long enseignantId = rs.getLong("enseignant_id");
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                if (enseignantId != 0) {
                    enseignant = new Enseignant(enseignantId, firstName, lastName);
                }

                // Matière
                Matiere matiere = null;
                Long matiereId = rs.getLong("id_matiere");
                String matiereNom = rs.getString("matiere_nom");
                if (matiereId != 0) {
                    matiere = new Matiere(matiereId, matiereNom);
                }

                // Cours
                Cours cours = new Cours(
                        rs.getLong("id_cours"),
                        rs.getString("titre"),
                        rs.getString("fichier"),
                        rs.getString("type_cours"),
                        rs.getDate("date_creation"),
                        rs.getDate("deadline"),
                        enseignant,
                        matiere
                );

                coursList.add(cours);
            }

            tableCours.setItems(coursList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== Gestion des boutons =====

@FXML
private void handleAjouterCours(ActionEvent event) {
    try (Connection conn = Connexion.getConnection()) {

        // 1️⃣ Titre du cours
        TextInputDialog titreDialog = new TextInputDialog();
        titreDialog.setTitle("Ajouter un cours");
        titreDialog.setHeaderText(null);
        titreDialog.setContentText("Titre du cours :");
        String titre = titreDialog.showAndWait().orElse("").trim();
        if (titre.isEmpty()) return;

        // 2️⃣ Type du cours (Cours ou TP)
        ChoiceDialog<String> typeDialog = new ChoiceDialog<>("Cours", "Cours", "TP");
        typeDialog.setTitle("Type du cours");
        typeDialog.setHeaderText(null);
        typeDialog.setContentText("Choisir le type du cours :");
        String typeCours = typeDialog.showAndWait().orElse("");
        if (typeCours.isEmpty()) return;

        // 3️⃣ Choisir le fichier
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Sélectionner le fichier du cours");
        java.io.File fichierChoisi = fileChooser.showOpenDialog(null);
        if (fichierChoisi == null) return;
        String fichier = fichierChoisi.getAbsolutePath();

        // 4️⃣ Choisir Enseignant (obligatoire)
        ObservableList<Enseignant> enseignants = FXCollections.observableArrayList();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT u.id, u.firstName, u.lastName FROM utilisateur u " +
                        "JOIN enseignant e ON u.id = e.id")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                enseignants.add(new Enseignant(rs.getLong("id"), rs.getString("firstName"), rs.getString("lastName")));
            }
        }

        ChoiceDialog<Enseignant> enseignantDialog = new ChoiceDialog<>();
        enseignantDialog.getItems().addAll(enseignants);
        enseignantDialog.setTitle("Enseignant");
        enseignantDialog.setHeaderText(null);
        enseignantDialog.setContentText("Sélectionnez l'enseignant :");
        Enseignant enseignantChoisi = enseignantDialog.showAndWait().orElse(null);

        if (enseignantChoisi == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Vous devez sélectionner un enseignant !");
            alert.showAndWait();
            return;
        }

        // 5️⃣ Choisir Matière (obligatoire)
        ObservableList<Matiere> matieres = FXCollections.observableArrayList();
        try (PreparedStatement ps = conn.prepareStatement("SELECT id_matiere, nom FROM matiere")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                matieres.add(new Matiere(rs.getLong("id_matiere"), rs.getString("nom")));
            }
        }

        ChoiceDialog<Matiere> matiereDialog = new ChoiceDialog<>();
        matiereDialog.getItems().addAll(matieres);
        matiereDialog.setTitle("Matière");
        matiereDialog.setHeaderText(null);
        matiereDialog.setContentText("Sélectionnez la matière :");
        Matiere matiereChoisie = matiereDialog.showAndWait().orElse(null);

        if (matiereChoisie == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Vous devez sélectionner une matière !");
            alert.showAndWait();
            return;
        }

        // 6️⃣ Deadline
        java.sql.Date deadline = null;
        if (typeCours.equals("Cours") || typeCours.equals("TP")) {
            TextInputDialog deadlineDialog = new TextInputDialog("yyyy-MM-dd");
            deadlineDialog.setTitle("Deadline");
            deadlineDialog.setHeaderText(null);
            deadlineDialog.setContentText("Deadline (yyyy-MM-dd) :");
            String deadlineStr = deadlineDialog.showAndWait().orElse("").trim();
            if (!deadlineStr.isEmpty()) {
                deadline = java.sql.Date.valueOf(deadlineStr);
            }
        }

        // 7️⃣ Date de création = aujourd'hui
        java.sql.Date dateCreation = new java.sql.Date(System.currentTimeMillis());

        // 8️⃣ Insertion dans la BD
        String sql = "INSERT INTO cours (titre, fichier, type_cours, date_creation, deadline, enseignant_id, matiere_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titre);
            ps.setString(2, fichier);
            ps.setString(3, typeCours);
            ps.setDate(4, dateCreation);
            ps.setDate(5, deadline);
            ps.setLong(6, enseignantChoisi.getIdEnseignant()); // ← correction ici
            ps.setLong(7, matiereChoisie.getIdMatiere());
            ps.executeUpdate();
        }

        // 9️⃣ Recharger la table
        loadCours();

    } catch (SQLException e) {
        e.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur SQL");
        alert.setHeaderText(null);
        alert.setContentText("Erreur lors de l'ajout du cours : " + e.getMessage());
        alert.showAndWait();
    }
}


    @FXML
    private void handleSupprimerCours(ActionEvent event) {
        Cours selectedCours = tableCours.getSelectionModel().getSelectedItem();
        if (selectedCours != null) {
            try (Connection conn = Connexion.getConnection();
                 PreparedStatement ps = conn.prepareStatement("DELETE FROM cours WHERE id_cours = ?")) {
                ps.setLong(1, selectedCours.getIdCours());
                ps.executeUpdate();
                loadCours();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Attention");
            alert.setHeaderText(null);
            alert.setContentText("Aucun cours sélectionné !");
            alert.showAndWait();
        }
    }
}
