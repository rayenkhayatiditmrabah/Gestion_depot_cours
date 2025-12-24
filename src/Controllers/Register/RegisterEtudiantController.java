package Controllers.Register;


import base_de_donnees.Connexion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;




public class RegisterEtudiantController {

	 @FXML
	    private TextField nomField;
	    @FXML
	    private TextField prenomField;
	    @FXML
	    private TextField emailField;
	    @FXML
	    private PasswordField passwordField;
	    @FXML
	    private PasswordField confirmPasswordField;
	    @FXML
	    private TextField niveauField;
	    @FXML
	    private DatePicker dateNaissancePicker;
	    @FXML
	    private Button registerBtn;

	    @FXML
	    private void onRegister(ActionEvent event) {
	        // 1️⃣ Validation des champs
	        if (!validateFields()) return;

	        String nom = nomField.getText().trim();
	        String prenom = prenomField.getText().trim();
	        String email = emailField.getText().trim();
	        String password = passwordField.getText();
	        String niveau = niveauField.getText().trim();
	        LocalDate localDate = dateNaissancePicker.getValue();
	        java.sql.Date dateNaissance = java.sql.Date.valueOf(localDate);

	        // 2️⃣ Connexion à la base et insertion
	        String sqlUser = "INSERT INTO utilisateur(firstName, lastName, email, password, role, actif) VALUES (?, ?, ?, ?, ?, ?)";
	        String sqlEtudiant = "INSERT INTO etudiant(idEtudiant, niveau, dateInscrit) VALUES (?, ?, ?)";

	        try (Connection conn = Connexion.getConnection();
	             PreparedStatement psUser = conn.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS)) {

	          

	            // Insertion utilisateur
	            psUser.setString(1, nom);
	            psUser.setString(2, prenom);
	            psUser.setString(3, email);
	            psUser.setString(4, password);
	            psUser.setString(5, "Etudiant");
	            psUser.setBoolean(6, false);

	            int affectedRows = psUser.executeUpdate();
	            if (affectedRows == 0) {
	                throw new SQLException("Échec de l'insertion de l'utilisateur.");
	            }

	            // Récupérer l'ID généré
	            long idUtilisateur;
	            try (ResultSet rs = psUser.getGeneratedKeys()) {
	                if (rs.next()) {
	                    idUtilisateur = rs.getLong(1);
	                } else {
	                    throw new SQLException("Échec de récupération de l'ID utilisateur.");
	                }
	            }

	            // Insertion étudiant
	            try (PreparedStatement psEtudiant = conn.prepareStatement(sqlEtudiant)) {
	                psEtudiant.setLong(1, idUtilisateur);
	                psEtudiant.setString(2, niveau);
	                psEtudiant.setDate(3, dateNaissance);
	                psEtudiant.executeUpdate();
	            }

	            // Succès
	            showAlert(Alert.AlertType.INFORMATION, "Succès", "Étudiant enregistré avec succès !");
	            clearFields();

	        } catch (SQLException ex) {
	            ex.printStackTrace();
	            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de l'enregistrement : " + ex.getMessage());
	        }
	    }

	    // Validation des champs
	    private boolean validateFields() {
	        if (nomField.getText().trim().isEmpty() || prenomField.getText().trim().isEmpty() ||
	            emailField.getText().trim().isEmpty() || passwordField.getText().isEmpty() ||
	            confirmPasswordField.getText().isEmpty() || niveauField.getText().trim().isEmpty() ||
	            dateNaissancePicker.getValue() == null) {

	            showAlert(Alert.AlertType.ERROR, "Erreur", "Veuillez remplir tous les champs.");
	            return false;
	        }

	        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
	            showAlert(Alert.AlertType.ERROR, "Erreur", "Les mots de passe ne correspondent pas !");
	            return false;
	        }

	        return true;
	    }

	    // Afficher alert
	    private void showAlert(Alert.AlertType type, String titre, String message) {
	        Alert alert = new Alert(type);
	        alert.setTitle(titre);
	        alert.setHeaderText(null);
	        alert.setContentText(message);
	        alert.showAndWait();
	    }

	    // Réinitialiser les champs
	    private void clearFields() {
	        nomField.clear();
	        prenomField.clear();
	        emailField.clear();
	        passwordField.clear();
	        confirmPasswordField.clear();
	        niveauField.clear();
	        dateNaissancePicker.setValue(null);
	    }
	    @FXML
	    private void openRegisterPage(ActionEvent event) {
	        try {
	            // Charger le FXML de la page d'inscription
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("/JavaFx/register.fxml"));
	            Parent root = loader.load();

	            // Récupérer la fenêtre actuelle
	            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

	            // Créer la nouvelle scène et l’afficher
	            Scene scene = new Scene(root);
	            stage.setScene(scene);
	            stage.show();
	        } catch (IOException e) {
	            e.printStackTrace();
	            // Optionnel : afficher une alerte d'erreur
	            Alert alert = new Alert(Alert.AlertType.ERROR);
	            alert.setTitle("Erreur");
	            alert.setHeaderText("Impossible d’ouvrir la page d’inscription");
	            alert.setContentText(e.getMessage());
	            alert.showAndWait();
	        }
	    }
	}
