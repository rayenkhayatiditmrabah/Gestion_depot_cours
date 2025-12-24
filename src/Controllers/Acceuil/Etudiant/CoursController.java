package Controllers.Acceuil.Etudiant;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.beans.property.SimpleStringProperty;
import Entities.Cours;
import Entities.Matiere;
import Entities.Enseignant;
import base_de_donnees.Connexion;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CoursController {

    @FXML
    private TableView<Cours> tableView;

    @FXML
    private TableColumn<Cours, String> matiereCol;

    @FXML
    private TableColumn<Cours, String> titreCol;

    @FXML
    private TableColumn<Cours, String> enseignantCol;

    private ObservableList<Cours> coursList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Colonne Matière
        matiereCol.setCellValueFactory(cellData -> {
            Matiere m = cellData.getValue().getMatiere();
            return new SimpleStringProperty(m != null ? m.getNom() : "");
        });

        // Colonne Titre
        titreCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getTitre())
        );

        // Colonne Enseignant : Nom complet
        enseignantCol.setCellValueFactory(cellData -> {
            Enseignant e = cellData.getValue().getEnseignant();
            if (e != null) {
                String nomComplet = (e.getFirstName() != null ? e.getFirstName() : "") + " " +
                                    (e.getLastName() != null ? e.getLastName() : "");
                return new SimpleStringProperty(nomComplet.trim());
            } else {
                return new SimpleStringProperty("");
            }
        });

        loadCours();
    }

    private void loadCours() {
        coursList.clear();

        String query = """
                SELECT c.id_cours, c.titre, 
                       m.id_matiere, m.nom AS matiere_nom,
                       e.id AS enseignant_id, e.specialite, e.departement, e.experience,
                       u.id AS utilisateur_id, u.firstName, u.lastName
                FROM cours c
                LEFT JOIN matiere m ON c.matiere_id = m.id_matiere
                LEFT JOIN enseignant e ON c.enseignant_id = e.id
                LEFT JOIN utilisateur u ON e.id = u.id
                """;

        try {
            Connection con = Connexion.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                // Matière
                Matiere matiere = new Matiere();
                matiere.setIdMatiere(rs.getLong("id_matiere"));
                matiere.setNom(rs.getString("matiere_nom"));

                // Enseignant
                Enseignant enseignant = new Enseignant(
                        rs.getLong("utilisateur_id"),          // id Utilisateur (super)
                        rs.getString("firstName"),             // firstName
                        rs.getString("lastName"),              // lastName
                        null,                                  // email
                        null,                                  // password
                        null,                                  // actif
                        rs.getLong("enseignant_id"),           // idEnseignant spécifique
                        rs.getString("specialite"),            // specialite
                        rs.getString("departement"),           // departement
                        rs.getInt("experience")                // experience
                );

                // Cours
                Cours c = new Cours();
                c.setIdCours(rs.getLong("id_cours"));
                c.setTitre(rs.getString("titre"));
                c.setMatiere(matiere);
                c.setEnseignant(enseignant);

                coursList.add(c);
            }

            tableView.setItems(coursList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
