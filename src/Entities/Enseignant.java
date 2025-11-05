package Entities;

import java.util.Date;

public class Enseignant extends Utilisateur{
	private Long IdEnseignant;
	private String Matiere;
	private Date DateNaiss;

	
	public Enseignant(Long id, String FirstName, String LastName, String Email, String Password, String Role, Boolean Actif,
            Long IdEnseigant, String Matiere, Date DateNaiss ) {
		super(id,FirstName,LastName,Email,Password,Actif);
        super.setRole("Etudiant");
		this.IdEnseignant=IdEnseigant;
		this.Matiere=Matiere;
		this.DateNaiss=DateNaiss;
		
	}


	public Long getIdEnseignant() {
		return IdEnseignant;
	}


	public void setIdEnseignant(Long idEnseignant) {
		IdEnseignant = idEnseignant;
	}


	public String getMatiere() {
		return Matiere;
	}


	public void setMatiere(String matiere) {
		Matiere = matiere;
	}


	public Date getDateNaiss() {
		return DateNaiss;
	}


	public void setDateNaiss(Date dateNaiss) {
		DateNaiss = dateNaiss;
	}
	public void a() {
		
	}

}
