package Controllers.Acceuil;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class CreateEnseignantFormController {

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField emailField;
    @FXML private TextField specialiteField;
    @FXML private TextField departementField;
    @FXML private TextField experienceField;
    @FXML private PasswordField passwordField;

    // Informations pour l'envoi des mails
    private final String senderEmail = "rayenkhayati9@gmail.com";
    private final String senderPassword = "Under.111"; // App Password Gmail

    // Connexion à la BD
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/depot_de_cours", "root", "");
    }

    @FXML
    private void saveEnseignant() {
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();
        String specialite = specialiteField.getText().trim();
        String departement = departementField.getText().trim();
        int experience = 0;
        try {
            experience = Integer.parseInt(experienceField.getText().trim());
        } catch (NumberFormatException e) {
            experience = 0;
        }

        // Validation simple
        if(nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Tous les champs obligatoires doivent être remplis.");
            return;
        }

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            // Insérer dans utilisateur
            String insertUser = "INSERT INTO utilisateur (firstname, lastname, email, password, actif, role) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement pstUser = conn.prepareStatement(insertUser, Statement.RETURN_GENERATED_KEYS)) {
                pstUser.setString(1, nom);
                pstUser.setString(2, prenom);
                pstUser.setString(3, email);
                pstUser.setString(4, password); // Peut utiliser hash + salt si besoin
                pstUser.setBoolean(5, true);
                pstUser.setString(6, "ENSEIGNANT");
                pstUser.executeUpdate();

                ResultSet rs = pstUser.getGeneratedKeys();
                if (rs.next()) {
                    long userId = rs.getLong(1);

                    // Insérer dans enseignant
                    String insertEnseignant = "INSERT INTO enseignant (id, specialite, departement, experience) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement pstEns = conn.prepareStatement(insertEnseignant)) {
                        pstEns.setLong(1, userId);
                        pstEns.setString(2, specialite);
                        pstEns.setString(3, departement);
                        pstEns.setInt(4, experience);
                        pstEns.executeUpdate();
                    }

                    conn.commit();

                    // Envoyer email
                    sendEmail(email, "Vos identifiants de connexion", "Bonjour " + nom + ",\n\nVotre compte a été créé.\nEmail: " + email + "\nMot de passe: " + password);

                    showAlert(Alert.AlertType.INFORMATION, "Succès", "Enseignant créé et email envoyé !");
                    clearFields();
                }
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de l'insertion : " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Connexion à la base impossible : " + e.getMessage());
        } catch (MessagingException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur Email", "Impossible d'envoyer l'email : " + e.getMessage());
        }
    }

    private void sendEmail(String toEmail, String subject, String body) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(senderEmail));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        message.setSubject(subject);
        message.setText(body);

        Transport.send(message);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearFields() {
        nomField.clear();
        prenomField.clear();
        emailField.clear();
        passwordField.clear();
        specialiteField.clear();
        departementField.clear();
        experienceField.clear();
    }
}
