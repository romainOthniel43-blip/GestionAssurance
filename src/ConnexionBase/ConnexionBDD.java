package ConnexionBase;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnexionBDD {
	private static String url="jdbc:mysql://localhost:3306/gestionassurance_bd";
	private static String user="root";
	private static String pwd="kasongo12";
	
	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(url, user, pwd);
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
