package Controllers.Acceuil.Enseignant;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

import base_de_donnees.Connexion;

import java.security.MessageDigest;

public class ProfilController implements Initializable {

    @FXML
    private ImageView avatarImageView;
    @FXML
    private Text txtFirstName;
    @FXML
    private Text txtLastName;
    @FXML
    private Text txtEmail;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        chargerProfilConnecte();
    }

    private void chargerProfilConnecte() {
        try {
            Connection conn = Connexion.getConnection();
            String sql = "SELECT firstName, lastName, email FROM utilisateur WHERE actif=1 LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                String email = rs.getString("email");

                txtFirstName.setText(firstName);
                txtLastName.setText(lastName);
                txtEmail.setText(email);

                // Générer l'avatar Gravatar
                String gravatarURL = "https://www.gravatar.com/avatar/" + md5Hex(email.trim().toLowerCase()) + "?s=120&d=identicon";
                avatarImageView.setImage(new Image(gravatarURL));
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String md5Hex(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
