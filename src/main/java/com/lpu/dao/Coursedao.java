package com.lpu.dao;

import com.lpu.entity.Course;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Coursedao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("post");
	
	public Course saveCourse(Course c) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(c);
		et.commit();
		em.close();
		return c;
	}
	public Course findCourseByid(int id) {
		EntityManager em = emf.createEntityManager();
		Course c = em.find(Course.class, id);
		em.close();
		return c;
	}
	public void updateTrainer(int id,String name) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Course c = em.find(Course.class, id);
		
		et.begin();
		if(c !=null) {
			c.setTrainer(name);;
			em.merge(c);
		}
		et.commit();
		em.close();
	}
	

}
