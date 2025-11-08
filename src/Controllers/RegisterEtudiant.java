package Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
public class RegisterEtudiant {
    @FXML
    private TextField emailField;

    @FXML
    private TextField passwordField;

    @FXML
    private Label messageLabel;
   

    @FXML
    private void login() {
        String email = emailField.getText();
        String password = passwordField.getText();
        if (email.equals("admin") && password.equals("1234")) {
            messageLabel.setText("Authentification réussie !");
        } else {
            messageLabel.setText("Email ou mot de passe incorrect.");
        }
    }
}
