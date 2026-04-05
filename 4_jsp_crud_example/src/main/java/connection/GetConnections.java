package connection;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnections{
	public static Connection getConnect() {
		Connection con = null;
		try {
			Class.forName(GetDetails.DRIVER);
			con = DriverManager.getConnection(GetDetails.URL,GetDetails.USER,GetDetails.PASSWORD);
			
			String dbquery = "create database if not exists ajax";
			Statement st = con.createStatement();
			st.execute(dbquery);
			
			String usequery = "use ajax";
			Statement stuse = con.createStatement();
			stuse.execute(usequery);
			
			String createQuery = "create table if not exists jsp_user(uid int auto_increment primary key,username varchar(45) not null,email varchar(45) unique not null,password varchar(45) not null,address varchar(45) not null)";
			Statement stmtCreate = con.createStatement();
			stmtCreate.execute(createQuery);
			
		}catch(SQLException | ClassNotFoundException e) {
			System.out.println(e);
		}
		return con;
	}
}