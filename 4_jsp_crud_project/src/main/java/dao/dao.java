package dao;
import java.sql.*;
import java.util.*;
import connection.GetConnections;
import dto.HabitLog;
import dto.dto;

public class dao {
    public int addHabit(dto habit) {
        int i = 0;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO habit(habit_name, description, category, frequency, priority, created_date, active, count) VALUES(?,?,?,?,?,CURDATE(),?,0)");
            ps.setString(1, habit.getHabit_name());
            ps.setString(2, habit.getDescription());
            ps.setString(3, habit.getCategory());
            ps.setString(4, habit.getFrequency());
            ps.setString(5, habit.getPriority()); // New
            ps.setBoolean(6, habit.isActive());
            i = ps.executeUpdate();
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return i;
    }

    // Updated to support Filtering by Category
    public List<dto> getAllHabit(String categoryFilter) {
        List<dto> list = new ArrayList<>();
        String sql = "SELECT * FROM habit ORDER BY habit_id DESC";
        
        // If user selects a specific category, change the query
        if(categoryFilter != null && !categoryFilter.equals("All")) {
            sql = "SELECT * FROM habit WHERE category='" + categoryFilter + "' ORDER BY habit_id DESC";
        }

        try (Connection con = GetConnections.getConnect()) {
            ResultSet rs = con.createStatement().executeQuery(sql);
            while(rs.next()) {
                dto obj = new dto();
                obj.setHabit_id(rs.getInt("habit_id"));
                obj.setHabit_name(rs.getString("habit_name"));
                obj.setDescription(rs.getString("description"));
                obj.setCategory(rs.getString("category"));
                obj.setFrequency(rs.getString("frequency"));
                obj.setPriority(rs.getString("priority")); // New
                obj.setCount(rs.getInt("count"));          // New
                obj.setCreatedat(rs.getDate("created_date"));
                obj.setActive(rs.getBoolean("active"));
                list.add(obj);
            }
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return list;
    }

    public dto getHabitById(int id) {
        dto habit = null;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM habit WHERE habit_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                habit = new dto();
                habit.setHabit_id(rs.getInt("habit_id"));
                habit.setHabit_name(rs.getString("habit_name"));
                habit.setDescription(rs.getString("description"));
                habit.setCategory(rs.getString("category"));
                habit.setFrequency(rs.getString("frequency"));
                habit.setPriority(rs.getString("priority")); // New
                habit.setCreatedat(rs.getDate("created_date"));
                habit.setActive(rs.getBoolean("active"));
            }
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return habit;
    }

    public int updateById(dto habit) {
        int i = 0;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE habit SET habit_name=?, description=?, category=?, frequency=?, priority=?, active=? WHERE habit_id=?");
            ps.setString(1, habit.getHabit_name());
            ps.setString(2, habit.getDescription());
            ps.setString(3, habit.getCategory());
            ps.setString(4, habit.getFrequency());
            ps.setString(5, habit.getPriority()); // New
            ps.setBoolean(6, habit.isActive());
            ps.setInt(7, habit.getHabit_id());
            i = ps.executeUpdate();
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return i;
    }

    public int deleteHabit(int id) {
        int i = 0;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM habit WHERE habit_id=?");
            ps.setInt(1, id);
            i = ps.executeUpdate();
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return i;
    }
    
    public int incrementCount(int id) {
        int i = 0;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement("UPDATE habit SET count = count + 1 WHERE habit_id=?");
            ps.setInt(1, id);
            i = ps.executeUpdate();
        } catch(Exception e) { 
        	System.out.println(e);
        }
        return i;
    }
    
    public int addLog(int habitId) {
        int i = 0;
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO habit_logs (habit_id) VALUES (?)");
            ps.setInt(1, habitId);
            i = ps.executeUpdate();
        } catch(Exception e) { 
            e.printStackTrace(); 
        }
        return i;
    }

    public List<HabitLog> getLogsByHabitId(int habitId) {
        List<HabitLog> logs = new ArrayList<>();
        try (Connection con = GetConnections.getConnect()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM habit_logs WHERE habit_id = ? ORDER BY completed_at DESC");
            ps.setInt(1, habitId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                HabitLog log = new HabitLog();
                log.setLogId(rs.getInt("log_id"));
                log.setHabitId(rs.getInt("habit_id"));
                log.setCompletedAt(rs.getTimestamp("completed_at"));
                logs.add(log);
            }
        } catch(Exception e) { 
            e.printStackTrace(); 
        }
        return logs;
    }
}