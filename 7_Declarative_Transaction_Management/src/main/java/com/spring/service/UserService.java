package com.spring.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.UserDao;
import com.spring.model.User;

@Service
public class UserService{
		private UserDao userDao;
		public UserService(UserDao userDao) {
			this.userDao = userDao;
		}
		
		@Transactional
		public void actionPerformed(User u) {
			userDao.addUser(u);
			userDao.addAuditLog("Welcome to User : "+u.getUsername());
			System.out.println("Rollback hone vala hai ");
//			if(true)
//				throw new RuntimeException("Rollback takes place "); 
		}
}