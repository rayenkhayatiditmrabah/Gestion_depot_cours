package Controllers.Acceuil.Etudiant;

import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import base_de_donnees.Connexion;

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
            String sql = "SELECT firstName, lastName, email FROM utilisateur WHERE actif = 1 LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                txtFirstName.setText("Prénom : " + rs.getString("firstName"));
                txtLastName.setText("Nom : " + rs.getString("lastName"));
                txtEmail.setText("Email : " + rs.getString("email"));

                String email = rs.getString("email");
                String gravatarURL = "https://www.gravatar.com/avatar/"
                        + md5Hex(email.toLowerCase().trim())
                        + "?s=120&d=identicon";

                avatarImageView.setImage(new Image(gravatarURL));
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String md5Hex(String value) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }
}
