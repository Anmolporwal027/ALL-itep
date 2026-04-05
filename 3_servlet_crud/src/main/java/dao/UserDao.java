package dao;
import java.sql.*;
import java.util.*;
import connection.GetConnection;
import dto.UserDto;

public class UserDao {

    // Modified to include unit
    public int addProduct(UserDto userDto) {
        int i = 0;
        try (Connection con = GetConnection.getConnect()) {
            String sql = "INSERT INTO product(name, quantity, price, category, description, unit) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, userDto.getName());
            ps.setString(2, userDto.getQuantity());
            ps.setString(3, userDto.getPrice());
            ps.setString(4, userDto.getCategory());
            ps.setString(5, userDto.getDescription());
            ps.setString(6, userDto.getUnit()); // Set Unit
            i = ps.executeUpdate();
        } catch (Exception e) { i = 2; System.out.println(e);}
        return i;
    }


    public boolean addCategory(String categoryName) {
        try (Connection con = GetConnection.getConnect()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO categories(name) VALUES(?)");
            ps.setString(1, categoryName);
            ps.executeUpdate();
            return true;
        } catch (Exception e) { return false; }
    }

 
    public List<String> getAllCategories() {
        List<String> list = new ArrayList<>();
        try (Connection con = GetConnection.getConnect()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT name FROM categories ORDER BY name");
            while(rs.next()) {
                list.add(rs.getString("name"));
            }
        } catch (Exception e) {}
        return list;
    }

    public boolean loginUser(String email, String password) {
        boolean status = false;
        try (Connection con = GetConnection.getConnect()) {
            PreparedStatement ps = con.prepareStatement("select * from Padmin where email=? and password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            status = rs.next();
        } catch (Exception e) {}
        return status;
    }

    public List<UserDto> getAllProduct(String sort) {
        List<UserDto> list = new ArrayList<>();
        try (Connection con = GetConnection.getConnect()) {
            String sql = "SELECT * FROM product WHERE 1=1";
            
            if (sort != null && !sort.isEmpty()) {
                if (sort.equals("name_asc")) sql += " ORDER BY name ASC";
                else if (sort.equals("price_asc")) sql += " ORDER BY CAST(price AS DECIMAL(10,2)) ASC";
                else { sql += " AND category = '" + sort + "'"; }
            }
            
            ResultSet rs = con.prepareStatement(sql).executeQuery();
            while (rs.next()) {
                UserDto p = new UserDto();
                p.setId(rs.getInt("pid"));
                p.setName(rs.getString("name"));
                p.setQuantity(rs.getString("quantity"));
                p.setPrice(rs.getString("price"));
                p.setCategory(rs.getString("category"));
                p.setDescription(rs.getString("description"));
                p.setUnit(rs.getString("unit")); // Get Unit
                list.add(p);
            }
        } catch (Exception e) { System.out.println(e); }
        return list;
    }

    public List<UserDto> getLowStock() {
        List<UserDto> list = new ArrayList<>();
        try (Connection con = GetConnection.getConnect()) {
            ResultSet rs = con.prepareStatement("SELECT * FROM product WHERE CAST(quantity AS UNSIGNED) < 10").executeQuery();
            while (rs.next()) {
                UserDto p = new UserDto();
                p.setId(rs.getInt("pid"));
                p.setName(rs.getString("name"));
                p.setQuantity(rs.getString("quantity"));
                p.setPrice(rs.getString("price"));
                p.setCategory(rs.getString("category"));
                p.setDescription(rs.getString("description"));
                p.setUnit(rs.getString("unit")); // Get Unit
                list.add(p);
            }
        } catch (Exception e) {}
        return list;
    }

    public UserDto getProductById(int id) {
        UserDto p = null;
        try (Connection con = GetConnection.getConnect()) {
            PreparedStatement ps = con.prepareStatement("select * from product where pid=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new UserDto();
                p.setId(rs.getInt("pid"));
                p.setName(rs.getString("name"));
                p.setQuantity(rs.getString("quantity"));
                p.setPrice(rs.getString("price"));
                p.setCategory(rs.getString("category"));
                p.setDescription(rs.getString("description"));
                p.setUnit(rs.getString("unit")); // Get Unit
            }
        } catch (Exception e) {}
        return p;
    }

    // Modified Update
    public int updateProduct(UserDto p) {
        try (Connection con = GetConnection.getConnect()) {
            PreparedStatement ps = con.prepareStatement("UPDATE product SET name=?, quantity=?, price=?, category=?, description=?, unit=? WHERE pid=?");
            ps.setString(1, p.getName());
            ps.setString(2, p.getQuantity());
            ps.setString(3, p.getPrice());
            ps.setString(4, p.getCategory());
            ps.setString(5, p.getDescription());
            ps.setString(6, p.getUnit()); // Set Unit
            ps.setInt(7, p.getId());
            return ps.executeUpdate();
        } catch (Exception e) { return 0; }
    }

    public int deleteProductById(int id) {
        try (Connection con = GetConnection.getConnect()) {
            PreparedStatement ps = con.prepareStatement("delete from product where pid=?");
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) { return 0; }
    }
}