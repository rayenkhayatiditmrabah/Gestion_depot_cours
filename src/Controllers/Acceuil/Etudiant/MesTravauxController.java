package Controllers.Acceuil.Etudiant;

import base_de_donnees.Connexion;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class MesTravauxController implements Initializable {

    @FXML
    private TableView<Travail> tableTravaux;

    @FXML
    private TableColumn<Travail, String> tpColumn;

    @FXML
    private TableColumn<Travail, LocalDate> dateRemiseColumn;

    @FXML
    private TableColumn<Travail, String> descriptionColumn;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tpColumn.setCellValueFactory(new PropertyValueFactory<>("tp"));
        dateRemiseColumn.setCellValueFactory(new PropertyValueFactory<>("dateRemise"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        ObservableList<Travail> travaux = FXCollections.observableArrayList();

        try (Connection conn = Connexion.getConnection()) {
            // Récupérer l'ID de l'étudiant actif
            int idEtudiant = -1;
            String sqlEtudiant = "SELECT u.id AS id_etudiant " +
                                 "FROM utilisateur u " +
                                 "JOIN etudiant e ON e.idEtudiant = u.id " +
                                 "WHERE u.actif = 1 AND u.role = 'etudiant' LIMIT 1";

            try (PreparedStatement stmtEt = conn.prepareStatement(sqlEtudiant);
                 ResultSet rsEt = stmtEt.executeQuery()) {
                if (rsEt.next()) {
                    idEtudiant = rsEt.getInt("idEtudiant");
                }
            }

            if (idEtudiant != -1) {
                // Récupérer les travaux (espaces de remise) liés aux cours de l'étudiant
                String sqlTravaux = "SELECT e.nom_espace, e.deadline, e.description " +
                                    "FROM espace_remise e " +
                                    "WHERE e.cours_id IN (" +
                                    "    SELECT cours_id FROM cours_etudiant WHERE etudiant_id = ?" +
                                    ")";
                try (PreparedStatement stmtTrav = conn.prepareStatement(sqlTravaux)) {
                    stmtTrav.setInt(1, idEtudiant);
                    try (ResultSet rsTrav = stmtTrav.executeQuery()) {
                        while (rsTrav.next()) {
                            String tp = rsTrav.getString("nom_espace");
                            LocalDate dateRemise = rsTrav.getDate("deadline").toLocalDate();
                            String description = rsTrav.getString("description");

                            travaux.add(new Travail(tp, dateRemise, description));
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        tableTravaux.setItems(travaux);
        System.out.println("MesTravauxController chargé : " + travaux.size() + " travaux récupérés.");
    }

    public static class Travail {
        private final String tp;
        private final LocalDate dateRemise;
        private final String description;

        public Travail(String tp, LocalDate dateRemise, String description) {
            this.tp = tp;
            this.dateRemise = dateRemise;
            this.description = description;
        }

        public String getTp() { return tp; }
        public LocalDate getDateRemise() { return dateRemise; }
        public String getDescription() { return description; }
    }
}
