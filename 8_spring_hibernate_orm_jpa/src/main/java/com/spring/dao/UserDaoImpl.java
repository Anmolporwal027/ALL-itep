package com.spring.dao;

import java.util.List;

import org.hibernate.query.NativeQuery.ReturnableResultNode;
import org.springframework.stereotype.Repository;

import com.spring.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class UserDaoImpl implements UserDao{
	
	@PersistenceContext
	EntityManager em;
	
	@Override
	public void addUser(User u) {
		em.persist(u);
		System.out.println("User Added Successsful");
	}
	
	@Override
	public void updateUser(User u){
		em.merge(u);
		System.out.println("User UPdated Successfully");
	}
	
	@Override
	public void deleteUser(int id) {
		User u = em.find(User.class,id);
		if(u!=null) {
			em.remove(u);
			System.out.println("User deleted successfully");
		}else
			System.out.println("User Not Found");
	}
	
	@Override
	public User getUserById(int id) {
		User u = em.find(User.class,id );
		return u;
	}
	
	@Override 
	public List<User>getAllUser(){
		return em.createQuery("from User",User.class).getResultList();
	}
}
