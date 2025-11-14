package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

	private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
	private static final String USER = "system";
	private static final String PASSWORD = "wesley";

	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(URL, USER, PASSWORD);
			
		}catch (SQLException e) {
			System.out.println("Erro ao conectar com o banco: " + e.getMessage());
			return null;
		}
	}
}
