package Entities;

import java.util.Date;

public class Cours {
    private Long idCours;
    private String titre;
    private String fichier;
    private String typeCours; // "Cours", "TP", "TD", "Examen"
    private Date dateCreation;
    private Date deadline;
    private Enseignant enseignant;
    private Matiere matiere;

    public Cours() {}

    public Cours(Long idCours, String titre, String fichier, String typeCours, Date dateCreation, Date deadline,
                 Enseignant enseignant, Matiere matiere) {
        this.idCours = idCours;
        this.titre = titre;
        this.fichier = fichier;
        this.typeCours = typeCours;
        this.dateCreation = dateCreation;
        this.deadline = deadline;
        this.enseignant = enseignant;
        this.matiere = matiere;
    }

    // Getters et Setters
    public Long getIdCours() { return idCours; }
    public void setIdCours(Long idCours) { this.idCours = idCours; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getFichier() { return fichier; }
    public void setFichier(String fichier) { this.fichier = fichier; }
    public String getTypeCours() { return typeCours; }
    public void setTypeCours(String typeCours) { this.typeCours = typeCours; }
    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }
    public Matiere getMatiere() { return matiere; }
    public void setMatiere(Matiere matiere) { this.matiere = matiere; }
}
