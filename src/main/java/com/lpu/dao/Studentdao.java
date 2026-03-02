package com.lpu.dao;

import java.util.ArrayList;
import java.util.List;

import com.lpu.entity.Course;
import com.lpu.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Studentdao {
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("post");
	
	public Student saveStudent(Student s) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(s);
		et.commit();
		em.close();
		return s;
	}
	public Student findStudentByid(int id) {
		EntityManager em = emf.createEntityManager();
		Student s = em.find(Student.class, id);
		em.close();
		return s;
	}
	public void updateStudentMarks(int id,double marks) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = findStudentByid(id);
		
		et.begin();
		if(s !=null) {
			s.setMarks(marks);
			em.merge(s);
		}
		et.commit();
		em.close();
	}
	public void deleteStudentById(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, id);
		
		et.begin();
		if(s !=null) em.remove(s);
		et.commit();
		em.close();
	}
	public void assignCourseToStudent(int studentId, int courseId) {
	    EntityManager em = emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    et.begin();

	    Student student = em.find(Student.class, studentId);
	    Course course = em.find(Course.class, courseId);

	    if (student != null && course != null) {

	        List<Course> courses = student.getCourse();

	        if (courses == null) {
	            courses = new ArrayList<>();
	        }

	        courses.add(course);
	        student.setCourse(courses);

	        em.merge(student);
	    }

	    et.commit();
	    em.close();
	}


}
