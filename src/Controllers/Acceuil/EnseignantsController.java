package Controllers.Acceuil;

import Entities.Enseignant;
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

public class EnseignantsController {

    @FXML
    private TableView<Enseignant> tableEnseignants;

    @FXML
    private TableColumn<Enseignant, String> colNom;

    @FXML
    private TableColumn<Enseignant, String> colPrenom;

    @FXML
    private TableColumn<Enseignant, String> colEmail;

    @FXML
    private TableColumn<Enseignant, String> colMatiere;

    private final ObservableList<Enseignant> enseignants = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNom.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colMatiere.setCellValueFactory(new PropertyValueFactory<>("matiere"));

        chargerEnseignants();
    }

    private void chargerEnseignants() {
    	String sql = "SELECT id, firstname, lastname, email, password, actif FROM utilisateur WHERE role = 'ENSEIGNANT'";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/depot_de_cours", "root", "");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                enseignants.add(new Enseignant(
                        rs.getLong("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("password"),
                        sql, rs.getBoolean("aactif"),
                        rs.getLong("id"), null, null
                ));
            }

            tableEnseignants.setItems(enseignants);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
