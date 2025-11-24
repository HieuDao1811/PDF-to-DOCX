package Util;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCUtil {
	private static final String url = "jdbc:mysql://127.0.0.1:3306/pdf2docx";
	private static final String name = "root";
	private static final String password = "";
	
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(url, name, password);
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static void close(Connection conn) {
		try {
			if(conn != null) {
				conn.close();
			}
		} catch(Exception e) {
			e.printStackTrace();;
		}
	}
}
