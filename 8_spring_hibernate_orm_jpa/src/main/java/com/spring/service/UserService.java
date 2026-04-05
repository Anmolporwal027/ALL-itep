package com.spring.service;

import java.util.List;

import com.spring.model.User;

public interface UserService {
	void addUserService(User u);
	void updateUserService(User u);
	void deleteUserService(int id);
	User getUserByIdService(int id);
	List<User>getAllUserService();
}
