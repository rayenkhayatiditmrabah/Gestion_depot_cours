package Entities;

public class Matiere {
    private Long idMatiere;
    private String nom;

    public Matiere() {}

    public Matiere(Long idMatiere, String nom) {
        this.idMatiere = idMatiere;
        this.nom = nom;
    }

    // Getters et Setters
    public Long getIdMatiere() { return idMatiere; }
    public void setIdMatiere(Long idMatiere) { this.idMatiere = idMatiere; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String toString() {
        return nom; // affichera directement le nom de la matière
    }
    
}
