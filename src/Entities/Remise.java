package Entities;

import java.time.LocalDate;

public class Remise {

    private Long id;
    private String etudiant;
    private String cours;
    private String fichier;
    private LocalDate dateRemise;
    private Double note;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEtudiant() { return etudiant; }
    public void setEtudiant(String etudiant) { this.etudiant = etudiant; }

    public String getCours() { return cours; }
    public void setCours(String cours) { this.cours = cours; }

    public String getFichier() { return fichier; }
    public void setFichier(String fichier) { this.fichier = fichier; }

    public LocalDate getDateRemise() { return dateRemise; }
    public void setDateRemise(LocalDate dateRemise) { this.dateRemise = dateRemise; }

    public Double getNote() { return note; }
    public void setNote(Double note) { this.note = note; }
}
