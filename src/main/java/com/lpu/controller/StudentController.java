package com.lpu.controller;

import com.lpu.entity.Course;
import com.lpu.entity.Student;
import com.lpu.service.CourseService;
import com.lpu.service.StudentService;

public class StudentController {
	private static StudentService stuserv = new StudentService();
	private static CourseService corserv = new CourseService();
	
	public static void main(String[] args) {
		 Course c1 = corserv.addCourse("Java Fullstack", "chandan");
         Course c2 = corserv.addCourse("Spring Boot", "Suresh");
         
         Student s1 = stuserv.registerStudent("Vignan", 22, 88);
         Student s2 = stuserv.registerStudent("xyz", 21, 90);
         
         stuserv.assignCourse(s1.getId(), c1.getId());
         stuserv.assignCourse(s1.getId(), c2.getId());
         
         stuserv.assignCourse(s2.getId(), c1.getId());
         System.out.println("Courses Assigned Successfully");
         
		

		
	}

}
