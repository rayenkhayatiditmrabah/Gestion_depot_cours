package Controllers.Acceuil.Admin;

import base_de_donnees.Connexion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

import Entities.Utilisateur;

public class GestionUtilisateursController implements Initializable {

    @FXML private TableView<Utilisateur> tableUsers;
    @FXML private TableColumn<Utilisateur, Integer> idColumn;
    @FXML private TableColumn<Utilisateur, String> nomColumn;
    @FXML private TableColumn<Utilisateur, String> prenomColumn;
    @FXML private TableColumn<Utilisateur, String> emailColumn;
    @FXML private TableColumn<Utilisateur, String> roleColumn;
    @FXML private TableColumn<Utilisateur, Boolean> actifColumn;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    	idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
    	nomColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
    	prenomColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
    	emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
    	roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
    	actifColumn.setCellValueFactory(new PropertyValueFactory<>("actif"));

        loadUsers();
    }

    private void loadUsers() {
        ObservableList<Utilisateur> users = FXCollections.observableArrayList();

        try (Connection conn = Connexion.getConnection()) {

            String sql = "SELECT id, firstName, lastName, email, role, actif FROM utilisateur";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Utilisateur u = new Utilisateur(
                        rs.getLong("id"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("email")
                );

                u.setRole(rs.getString("role"));
                u.setActif(rs.getBoolean("actif"));

                users.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        tableUsers.setItems(users);
    }

}
