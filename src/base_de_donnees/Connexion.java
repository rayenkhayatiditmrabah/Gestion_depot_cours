package base_de_donnees;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
	static final String URL = "jdbc:mysql://localhost:3306/depot_de_cours";
    static final String USER = "root";
    static final String PASS = "";
    
    public static Connection getConnection() {
    	Connection conn = null;
        try {
            // Charger le driver 
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Connexion établie !");
            
        } catch (SQLException e) {
            System.out.println("❌ Erreur SQL : " + e.getMessage());
        } catch (ClassNotFoundException e) {
		
			e.printStackTrace();
		}
        return conn;
    	
    }

}
