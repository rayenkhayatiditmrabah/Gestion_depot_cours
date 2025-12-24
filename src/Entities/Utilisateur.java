package Entities;

public class Utilisateur {
	private Long Id;
	private String FirstName;
	private String LastName;
	private String Email;
	private String Password;

	private String Role;
	private Boolean Actif;
	
	
	
	

	
	
	public Utilisateur(Long Id, String FirstName, String LastName, String Email, String Password,Boolean Actif) {
		this.Id=Id;
		this.FirstName=FirstName;
		this.LastName=LastName;
		this.Email=Email;
		this.Password=Password;
		this.Actif=Actif;
		
	}
	
	public Utilisateur(Long id,
            String firstName,
            String lastName,
            String email) {
this.Id = id;
this.FirstName = firstName;
this.LastName = lastName;
this.Email = email;
}
	
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		this.Id = id;
	}
	public String getFirstName() {
		return FirstName;
	}
	public void setFirstName(String firstName) {
		this.FirstName = firstName;
	}
	public String getLastName() {
		return LastName;
	}
	public void setLastName(String lastName) {
		this.LastName = lastName;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		this.Email = email;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		this.Password = password;
	}
	public Boolean getActif() {
		return Actif;
	}
	public void setActif(Boolean actif) {
		this.Actif = actif;
	}
	public String getRole() {
		return this.Role;
	}
	public void setRole(String Role) {
		this.Role=Role;
	}
	
	
	

}
