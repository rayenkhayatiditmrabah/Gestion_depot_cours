package Controllers.Acceuil.Etudiant;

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
import java.time.LocalDate;
import java.util.ResourceBundle;

public class DeadlinesController implements Initializable {

    @FXML
    private TableView<Deadline> tableDeadlines;

    @FXML
    private TableColumn<Deadline, String> tpColumn;

    @FXML
    private TableColumn<Deadline, LocalDate> dateLimiteColumn;

    @FXML
    private TableColumn<Deadline, String> statutColumn;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Configurer les colonnes
        tpColumn.setCellValueFactory(new PropertyValueFactory<>("tp"));
        dateLimiteColumn.setCellValueFactory(new PropertyValueFactory<>("dateLimite"));
        statutColumn.setCellValueFactory(new PropertyValueFactory<>("statut"));

        ObservableList<Deadline> deadlines = FXCollections.observableArrayList();

        try (Connection conn = Connexion.getConnection()) {
            String sql = "SELECT nom_espace, deadline FROM espace_remise";
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    String tp = rs.getString("nom_espace");
                    LocalDate dateLimite = rs.getDate("deadline").toLocalDate();
                    String statut = dateLimite.isBefore(LocalDate.now()) ? "Terminé" : "En cours";

                    deadlines.add(new Deadline(tp, dateLimite, statut));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        tableDeadlines.setItems(deadlines);
        System.out.println("DeadlinesController chargé : " + deadlines.size() + " deadlines récupérées.");
    }

    // Modèle pour représenter un deadline
    public static class Deadline {
        private final String tp;
        private final LocalDate dateLimite;
        private final String statut;

        public Deadline(String tp, LocalDate dateLimite, String statut) {
            this.tp = tp;
            this.dateLimite = dateLimite;
            this.statut = statut;
        }

        public String getTp() { return tp; }
        public LocalDate getDateLimite() { return dateLimite; }
        public String getStatut() { return statut; }
    }
}
