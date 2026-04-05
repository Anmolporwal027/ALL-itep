package connnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection{
	public static Connection getConnect() {
		Connection con = null;
		
		try {
			Class.forName(GetDetails.DRIVER);
			con = DriverManager.getConnection(GetDetails.URL, GetDetails.USERNAME, GetDetails.PASSWORD);
			
			if(con != null) {
				System.out.println("Connection established successfully");
			}
			
		}catch(SQLException | ClassNotFoundException e ) {
			System.out.println(e);
		}
		return con;
	}
}