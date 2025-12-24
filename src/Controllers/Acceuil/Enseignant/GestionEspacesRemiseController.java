package Controllers.Acceuil.Enseignant;

import Entities.Cours;
import Entities.EspaceRemise;
import base_de_donnees.Connexion;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.*;
import java.time.LocalDate;

public class GestionEspacesRemiseController {

    @FXML private TextField txtNom;
    @FXML private TextArea txtDescription;
    @FXML private DatePicker dpDeadline;
    @FXML private ComboBox<String> cmbCours;
    @FXML private TableView<EspaceRemise> tblEspaces;
    @FXML private TableColumn<EspaceRemise, Long> colId;
    @FXML private TableColumn<EspaceRemise, String> colNom;
    @FXML private TableColumn<EspaceRemise, String> colCours;
    @FXML private TableColumn<EspaceRemise, LocalDate> colDeadline;

    private Connection conn;
    private ObservableList<EspaceRemise> espaceList = FXCollections.observableArrayList();
    private Long enseignantId = 1L; // à récupérer depuis la session

    public void initialize() {
        conn = Connexion.getConnection();
		System.out.println("✅ Connexion établie !");

        colId.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getIdEspace()));
        colNom.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNomEspace()));
        colCours.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCours().getTitre()));
        colDeadline.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getDeadline()));

        loadCours();
        loadEspaces();
    }

    @FXML
    private void ajouterEspace() {
        String nom = txtNom.getText();
        String desc = txtDescription.getText();
        String coursTitre = cmbCours.getValue();
        LocalDate deadline = dpDeadline.getValue();

        if(nom.isEmpty() || coursTitre == null) {
            showAlert("Erreur", "Veuillez remplir tous les champs !");
            return;
        }

        try {
            long coursId = getCoursIdByTitre(coursTitre);
            String sql = "INSERT INTO espace_remise (nom_espace, description, deadline, cours_id, enseignant_id) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, nom);
            pst.setString(2, desc);
            pst.setDate(3, Date.valueOf(deadline));
            pst.setLong(4, coursId);
            pst.setLong(5, enseignantId);
            pst.executeUpdate();
            showAlert("Succès", "Espace ajouté !");
            clearForm();
            loadEspaces();
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'ajouter l'espace !");
        }
    }

    @FXML
    private void supprimerEspace() {
        EspaceRemise selected = tblEspaces.getSelectionModel().getSelectedItem();
        if(selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un espace !");
            return;
        }
        try {
            String sql = "DELETE FROM espace_remise WHERE id_espace=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, selected.getIdEspace());
            pst.executeUpdate();
            showAlert("Succès", "Espace supprimé !");
            loadEspaces();
        } catch(SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de supprimer l'espace !");
        }
    }

    private void loadEspaces() {
        espaceList.clear();
        try {
            String sql = "SELECT e.id_espace, e.nom_espace, e.deadline, c.titre " +
                         "FROM espace_remise e JOIN cours c ON e.cours_id = c.id_cours " +
                         "WHERE e.enseignant_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, enseignantId);
            ResultSet rs = pst.executeQuery();
            while(rs.next()) {
                EspaceRemise e = new EspaceRemise();
                e.setIdEspace(rs.getLong("id_espace"));
                e.setNomEspace(rs.getString("nom_espace"));
                e.setDeadline(rs.getDate("deadline").toLocalDate());
                Cours c = new Cours();
                c.setTitre(rs.getString("titre"));
                e.setCours(c);
                espaceList.add(e);
            }
            tblEspaces.setItems(espaceList);
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void loadCours() {
        try {
            String sql = "SELECT titre FROM cours WHERE enseignant_id=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, enseignantId);
            ResultSet rs = pst.executeQuery();
            while(rs.next()) {
                cmbCours.getItems().add(rs.getString("titre"));
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }

    private long getCoursIdByTitre(String titre) throws SQLException {
        String sql = "SELECT id_cours FROM cours WHERE titre=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, titre);
        ResultSet rs = pst.executeQuery();
        if(rs.next()) return rs.getLong("id_cours");
        return 0;
    }

    private void clearForm() {
        txtNom.clear();
        txtDescription.clear();
        cmbCours.setValue(null);
        dpDeadline.setValue(null);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
