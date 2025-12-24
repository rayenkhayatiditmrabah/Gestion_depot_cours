package Controllers.Acceuil.Admin;

import Entities.Enseignant;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.util.UUID;
import Services.EmailService;

public class CreerEnseignantController {

    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField emailField;
    @FXML private TextField specialiteField;
    @FXML private TextField departementField;
    @FXML private TextField experienceField;

    @FXML
    private void creerEnseignant() {

        // 1️⃣ Récupération des données
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String specialite = specialiteField.getText();
        String departement = departementField.getText();
        int experience = Integer.parseInt(experienceField.getText());

        // 2️⃣ Générer mot de passe
        String password = genererMotDePasse();

        // 3️⃣ Créer l'objet Enseignant
        Enseignant enseignant = new Enseignant(
                null,
                firstName,
                lastName,
                email,
                password,
                true,
                null,
                specialite,
                departement,
                experience
        );

        // 4️⃣ Sauvegarde (DAO plus tard)
        System.out.println("Enseignant créé : " + enseignant.getEmail());

        // 5️⃣ Envoi email
        EmailService.envoyerEmail(
                email,
                "Vos coordonnées de connexion",
                "Bonjour " + firstName + ",\n\n"
                        + "Votre compte a été créé.\n\n"
                        + "Email : " + email + "\n"
                        + "Mot de passe : " + password + "\n\n"
                        + "Veuillez changer votre mot de passe après connexion."
        );

        showAlert("Succès", "Enseignant créé et email envoyé");
        clearFields();
    }

    private String genererMotDePasse() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        specialiteField.clear();
        departementField.clear();
        experienceField.clear();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.show();
    }
}
