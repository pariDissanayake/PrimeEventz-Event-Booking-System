package PrimeEventzPKG;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static String URL="jdbc:mysql://127.0.0.1:3306/primeeventz";
	private static String USER="root";
	private static String PASSWORD="primesh2002@";
	private static Connection con;
	
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection(URL, USER, PASSWORD);
		} catch (Exception e) {
			System.out.println("Database Not Connected!!");
		}
		return con;
	}
	
}
