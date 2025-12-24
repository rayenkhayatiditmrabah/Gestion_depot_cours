package Controllers.Acceuil;

import Entities.Etudiant;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;

public class EtudiantsController {

    @FXML
    private TableView<Etudiant> tableEtudiants;

    @FXML
    private TableColumn<Etudiant, String> colNom;

    @FXML
    private TableColumn<Etudiant, String> colPrenom;

    private final ObservableList<Etudiant> etudiants = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Correspond aux getters getNom() et getPrenom() de Etudiant
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        chargerEtudiants();
    }

    private void chargerEtudiants() {
        String sql = "SELECT id, firstname, lastname, email, password, actif FROM utilisateur WHERE role = 'ETUDIANT'";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/depot_de_cours", "root", "");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                etudiants.add(new Etudiant(
                        rs.getLong("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("password"),
                        sql, rs.getBoolean("actif"),
                        null, // IdEtudiant (peut être null si non utilisé)
                        null, // Niveau
                        new Date() // DateInscrit par défaut
                ));
            }

            tableEtudiants.setItems(etudiants);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
