package com.spring.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.RowMapper;
import com.spring.model.User;

@Repository
public class UserImpl implements UserDao {
	
	private JdbcTemplate jdbcTemplate;
	public UserImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	RowMapper<User> rowMapper =  new RowMapper<User>() {
		@Override
		public User mapRow(ResultSet rs,int rowno) throws SQLException {
			User user = new User();
			user.setId(rs.getInt(1));
			user.setUsername(rs.getString(2));
			user.setEmail(rs.getString(3));
			user.setAddress(rs.getString(4));
			return user;
		}
	};
		
		
	@Override
	public void addUser(User u) {
		String query = "Insert into userjdbctemplate (id,username,email,address) VALUES (?,?,?,?)";
		jdbcTemplate.update(query,u.getId(),u.getUsername(),u.getEmail(),u.getAddress());
	}
	
	@Override
	public void updateUser(User u) {
		String query = "Update userjdbctemplate set username=?,email=?,address=? WHERE id=?";
		jdbcTemplate.update(query,u.getUsername(),u.getEmail(),u.getAddress(),u.getId());
	}
	
	@Override
	public void deleteUser(int id) {
		String query = "DELETE from userjdbctemplate WHERE id=?";
		jdbcTemplate.update(query,id);
	}
	
	@Override
	public User getUser(int id) {
		String query = "select * from userjdbctemplate where id=?";
		return jdbcTemplate.queryForObject(query, rowMapper , id);
	}
	
	@Override
	public List<User>getAllUser() {
		String query = "select * from userjdbctemplate";
		return jdbcTemplate.query(query, rowMapper);
	}
}
