package connection;
import java.sql.*;

public class GetConnections {
    public static Connection getConnect() {
        Connection con = null;
        try {
            Class.forName(GetDetails.DRIVER);
            con = DriverManager.getConnection(GetDetails.URL, GetDetails.USER, GetDetails.PASSWORD);
            
            Statement st = con.createStatement();
            st.execute("CREATE DATABASE IF NOT EXISTS ajax");
            st.execute("USE ajax");
            
            String createQuery = "CREATE TABLE IF NOT EXISTS habit ("
                    + "habit_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "habit_name VARCHAR(100) NOT NULL, "
                    + "description TEXT, "
                    + "category VARCHAR(50), "
                    + "frequency VARCHAR(20), "
                    + "priority VARCHAR(20) DEFAULT 'Medium', "
                    + "count INT DEFAULT 0, "
                    + "created_date DATE NOT NULL, "
                    + "active BOOLEAN DEFAULT TRUE)";
            st.execute(createQuery);
            
            String logTableQuery = "CREATE TABLE IF NOT EXISTS habit_logs ("
                    + "log_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "habit_id INT NOT NULL, "
                    + "completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                    + "FOREIGN KEY (habit_id) REFERENCES habit(habit_id) ON DELETE CASCADE)";
            st.execute(logTableQuery);
        } catch(Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}