package com.spring.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.spring.model.User;

@Component
public interface UserDao{
	public void addUser(User u);
	public void updateUser(User u);
	public void deleteUser(int id);
	public User getUserById(int id);
	public List<User>getAllUser();
}

