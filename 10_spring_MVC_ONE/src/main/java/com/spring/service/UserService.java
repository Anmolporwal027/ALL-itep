package com.spring.service;



import java.util.List;

import com.spring.entity.User;

public interface UserService {
	public void addUser(User u);
	public boolean checkLogin(String email, String password);
	public boolean deleteUser(int id);
	public User updateUser(User u);
	public User getUserById(int id);
	public List<User>getAllUser();
}
