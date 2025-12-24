package Controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import base_de_donnees.Connexion;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginEtudiant {
    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField; 

    @FXML
    private Label messageLabel;

    @FXML
    private void login() {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();
        
 
        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }
        
      
        if (!isValidEmail(email)) {
            showAlert("Erreur", "Veuillez entrer un email valide.");
            return;
        }
        
      
        boolean isValid = validateUser(email, password);
        
        if (isValid) {
            showSuccess("Authentification réussie !");
         
        } else {
            showError("Email ou mot de passe incorrect.");
        }
    }
    
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
    

    private void showSuccess(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
        clearFields(); 
    }
    
    private void showError(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
    }
    
    private void clearFields() {
        emailField.clear();
        passwordField.clear();
    }
    
    private boolean validateUser(String email, String password) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        boolean isValid = false;
        
        try {
            conn = Connexion.getConnecton();
            if (conn == null) {
                showError("Erreur de connexion à la base de données");
                return false;
            }
            
            String sql = "SELECT * FROM etudiants WHERE email = ? AND password = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                isValid = true;
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                System.out.println("✅ Utilisateur connecté: " + prenom + " " + nom);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Erreur SQL lors de la validation : " + e.getMessage());
            showError("Erreur de base de données. Veuillez réessayer.");
            e.printStackTrace();
        } finally {
            // Fermeture sécurisée des ressources
            closeResources(rs, stmt, conn);
        }
        
        return isValid;
    }
    
    // Méthode utilitaire pour fermer les ressources
    private void closeResources(ResultSet rs, PreparedStatement stmt, Connection conn) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
            System.out.println("Erreur fermeture ResultSet: " + e.getMessage());
        }
        
        try {
            if (stmt != null) stmt.close();
        } catch (SQLException e) {
            System.out.println("Erreur fermeture PreparedStatement: " + e.getMessage());
        }
        
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Erreur fermeture Connection: " + e.getMessage());
        }
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    @FXML
    private void initialize() {
        messageLabel.setText("");
        
        emailField.textProperty().addListener((observable, oldValue, newValue) -> {
            messageLabel.setText("");
        });
        
        passwordField.textProperty().addListener((observable, oldValue, newValue) -> {
            messageLabel.setText("");
        });
    }
}