package com.practice.hiber;

import org.hibernate.SessionFactory;

import com.practice.hiber.entities.Student;
import com.practice.hiber.util.HibernateUtil;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
	
	StudentService studentService = new StudentService();
    public void getStudentTest() {
    Student Student=studentService.getById(1);
    System.out.println(Student.getStudent_name());
    }
}
