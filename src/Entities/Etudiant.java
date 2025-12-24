package Entities;

import java.util.Date;

public class Etudiant extends Utilisateur {
	
	
	 private Long idEtudiant;
	    private String niveau;
	    private Date dateInscription;
	
	    public Etudiant(Long id, String firstName, String lastName, String email, String password, Boolean actif,
                Long idEtudiant, String niveau, Date dateInscription) {
    super(id, firstName, lastName, email, password, actif);
    super.setRole("Etudiant"); // Définit le rôle après
    this.idEtudiant = idEtudiant;
    this.niveau = niveau;
    this.dateInscription = dateInscription;
}

// Getters et Setters
public Long getIdEtudiant() { return idEtudiant; }
public void setIdEtudiant(Long idEtudiant) { this.idEtudiant = idEtudiant; }
public String getNiveau() { return niveau; }
public void setNiveau(String niveau) { this.niveau = niveau; }
public Date getDateInscription() { return dateInscription; }
public void setDateInscription(Date dateInscription) { this.dateInscription = dateInscription; }
}
	

