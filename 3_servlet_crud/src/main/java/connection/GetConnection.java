package connection;
import java.sql.*;

public class GetConnection {
    public static Connection getConnect() {
        Connection con = null;
        try {
            Class.forName(GetDetails.DRIVER);
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/", GetDetails.USERNAME, GetDetails.PASSWORD);

            Statement stmt = con.createStatement();
            stmt.execute("create database if not exists ajax");
            stmt.execute("use ajax");

            stmt.execute("create table if not exists product(pid int auto_increment primary key, name varchar(45), quantity varchar(45), price varchar(45), category VARCHAR(45), description VARCHAR(255), unit VARCHAR(20))");

            stmt.execute("create table if not exists categories(cid int auto_increment primary key, name varchar(50) unique)");
            
            stmt.execute("insert ignore into categories(name) values ('Electronics'), ('Clothing'), ('Grocery'), ('Books'), ('Other')");

            stmt.execute("create table if not exists Padmin(pid int auto_increment primary key, name varchar(45), email varchar(45) unique, password varchar(45))");

            try {
                stmt.execute("ALTER TABLE product ADD COLUMN unit VARCHAR(20)");
            } catch (Exception ex) {
                // Column exists, ignore
            }

            String insertAdmin = "insert into Padmin(name,email,password) select ?,?,? where not exists (select 1 from Padmin where email=?)";
            PreparedStatement ps = con.prepareStatement(insertAdmin);
            ps.setString(1, "andrew");
            ps.setString(2, "andrew@gmail.com");
            ps.setString(3, "andrew@1234");
            ps.setString(4, "andrew@gmail.com");
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return con;
    }
}