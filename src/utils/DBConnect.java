package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
	private final static String DRIVER ="com.mysql.cj.jdbc.Driver";
	private final static String URL ="jdbc:mysql://localhost:3306/rikkei_hospital";
	private final static String USER ="root";
	private final static String PASS ="123456";
	public static Connection openConnection(){
		Connection con ;
		try{
			Class.forName(DRIVER);

			con= DriverManager.getConnection(URL,USER,PASS);
		}catch(ClassNotFoundException | SQLException e){
			throw new RuntimeException(e);
		}
		return con;
	}
}
