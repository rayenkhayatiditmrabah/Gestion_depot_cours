package Entities;


public class Note {
    private Long idNote;
    private Etudiant etudiant;
    private Cours cours;
    private double valeur;
    private String commentaire;

    public Note() {}

    public Note(Long idNote, Etudiant etudiant, Cours cours, double valeur, String commentaire) {
        this.idNote = idNote;
        this.etudiant = etudiant;
        this.cours = cours;
        this.valeur = valeur;
        this.commentaire = commentaire;
    }

    // Getters et Setters
    public Long getIdNote() { return idNote; }
    public void setIdNote(Long idNote) { this.idNote = idNote; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    public Cours getCours() { return cours; }
    public void setCours(Cours cours) { this.cours = cours; }
    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
