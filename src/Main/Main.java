package Main;

import java.sql.Connection;

import base_de_donnees.Connexion;

public class Main {
	public static void main (String[]args) {
		Connection conn = Connexion.getConnecton();

        if (conn != null) {
            System.out.println("✅ Connexion au serveur MySQL réussie !");
        } else {
            System.out.println("❌ Impossible de se connecter à MySQL.");
        }
		
		
	}

}
