package Entities;


public class Enseignant extends Utilisateur{
	 private Long idEnseignant;
	    private String specialite;
	    private String departement;
	    private int experience;

	 

	    public Enseignant(Long id, String firstName, String lastName, String email, String password, Boolean actif,
                Long idEnseignant, String specialite, String departement, int experience) {
 super(id, firstName, lastName, email, password, actif); // Appelle le constructeur actuel
 super.setRole("Enseignant"); // Définit le rôle après
 this.idEnseignant = idEnseignant;
 this.specialite = specialite;
 this.departement = departement;
 this.experience = experience;
}
	    public Enseignant(Long idEnseignant, String firstName, String lastName) {
	        super(null, firstName, lastName, null, null, null); // id, email, password, actif = null
	        this.idEnseignant = idEnseignant;
	        super.setRole("Enseignant");
	        this.specialite = "";
	        this.departement = "";
	        this.experience = 0;
	    }

	    // Getters et Setters
	    public Long getIdEnseignant() { return idEnseignant; }
	    public void setIdEnseignant(Long idEnseignant) { this.idEnseignant = idEnseignant; }
	    public String getSpecialite() { return specialite; }
	    public void setSpecialite(String specialite) { this.specialite = specialite; }
	    public String getDepartement() { return departement; }
	    public void setDepartement(String departement) { this.departement = departement; }
	    public int getExperience() { return experience; }
	    public void setExperience(int experience) { this.experience = experience; }
	    @Override
	    public String toString() {
	        return getFirstName() + " " + getLastName();
	    }
}
