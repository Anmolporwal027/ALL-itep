package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.UserDao;
import com.spring.model.User;

@Service
@Transactional
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserDao userDao;
	
	@Override
	public void addUserService(User u) {
		userDao.addUser(u);
	}
	
	@Override
	public void updateUserService(User u){
		userDao.updateUser(u);
	}
	
	@Override
	public void deleteUserService(int id) {
		userDao.deleteUser(id);
	}
	
	@Override
	public User getUserByIdService(int id) {
		return userDao.getUserById(id);
	}
	
	@Override
	public List<User>getAllUserService(){
		return userDao.getAllUser();
	}
}