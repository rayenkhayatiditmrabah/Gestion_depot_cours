package Entities;

import java.util.Date;

public class Etudiant extends Utilisateur {
	
	
	private Long IdEtudiant;
	private String Niveau;
	private Date DateInscrit;

	
	public Etudiant(Long id, String FirstName, String LastName, String Email, String Password, String Role, Boolean Actif,
            Long IdEtudiant, String Niveau, Date DateInscrit ) {
		super(id,FirstName,LastName,Email,Password,Actif);
        super.setRole("Etudiant");
		this.IdEtudiant=IdEtudiant;
		this.Niveau=Niveau;
		this.DateInscrit=DateInscrit;
		
	}


	public Long getIdEtudiant() {
		return IdEtudiant;
	}


	public void setIdEtudiant(Long idEtudiant) {
		IdEtudiant = idEtudiant;
	}


	public String getNiveau() {
		return Niveau;
	}


	public void setNiveau(String niveau) {
		Niveau = niveau;
	}


	public Date getDateInscrit() {
		return DateInscrit;
	}


	public void setDateInscrit(Date dateInscrit) {
		DateInscrit = dateInscrit;
	}
	
}
	

