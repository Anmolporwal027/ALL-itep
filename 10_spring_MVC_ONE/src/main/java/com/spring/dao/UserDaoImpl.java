package com.spring.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class UserDaoImpl implements UserDao {
	
	@PersistenceContext
	EntityManager em;
	
	@Override
	public void addUser(User u) {
		em.persist(u);
	}
	
	@Override
	public boolean checkLogin(String email, String password) {
		try {
	        User user = em.createQuery(
	            "SELECT u FROM User u WHERE u.email = :email AND u.password = :password",
	            User.class
	        )
	        .setParameter("email", email)
	        .setParameter("password", password)
	        .getSingleResult();

	        return true;
	    } catch (Exception e) {
	        return false; // credentials not matched
	    }
	}
	
	@Override
	public boolean deleteUser(int id) {
		User u = em.find(User.class,id);
		if(u != null) {
			em.remove(u);
			return true;
		}
		return false;
	}
	
	@Override
	public User getUserById(int id) {
		return em.find(User.class, id);
	}
	
	@Override
	public List<User>getAllUser(){
		return em.createQuery("from User",User.class).getResultList();
	}

	@Override
	public User updateUser(User user) {
		return em.merge(user);
	}
}
