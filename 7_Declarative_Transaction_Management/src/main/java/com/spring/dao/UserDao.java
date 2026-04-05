package com.spring.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.User;

@Repository
public class UserDao{
	private JdbcTemplate jdbcTemplate;
	public UserDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public void addUser(User u) {
		String query = "Insert into mytable(username,email,address) Values (?,?,?)";
		jdbcTemplate.update(query,u.getUsername(),u.getEmail(),u.getAddress());
	}
	
	public void addAuditLog(String msg) {
		String query = "Insert into myauditlog(auditmessage) Values (?)";
		jdbcTemplate.update(query,msg);
	}
}
