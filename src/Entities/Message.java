package Entities;

import java.util.Date;

public class Message {
    private Long idMessage;
    private Utilisateur emetteur;
    private Utilisateur destinataire;
    private String contenu;
    private Date dateEnvoi;

    public Message() {}

    public Message(Long idMessage, Utilisateur emetteur, Utilisateur destinataire, String contenu, Date dateEnvoi) {
        this.idMessage = idMessage;
        this.emetteur = emetteur;
        this.destinataire = destinataire;
        this.contenu = contenu;
        this.dateEnvoi = dateEnvoi;
    }

    // Getters et Setters
    public Long getIdMessage() { return idMessage; }
    public void setIdMessage(Long idMessage) { this.idMessage = idMessage; }
    public Utilisateur getEmetteur() { return emetteur; }
    public void setEmetteur(Utilisateur emetteur) { this.emetteur = emetteur; }
    public Utilisateur getDestinataire() { return destinataire; }
    public void setDestinataire(Utilisateur destinataire) { this.destinataire = destinataire; }
    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public Date getDateEnvoi() { return dateEnvoi; }
    public void setDateEnvoi(Date dateEnvoi) { this.dateEnvoi = dateEnvoi; }
}
