package com.spring.dao;

import java.util.List;

import com.spring.entity.User;

public interface UserDao {
	public void addUser(User u);
	public boolean checkLogin(String email, String password);
	public boolean deleteUser(int id);
	public User getUserById(int id);
	public List<User>getAllUser();
	public User updateUser(User u);
}
