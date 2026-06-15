package com.practice.hiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.practice.hiber.entities.Student;
import com.practice.hiber.entities.certifications;
import com.practice.hiber.util.HibernateUtil;

public class App{
	
	public static void main(String[] args) {
		System.out.println("Hello");
		System.out.println("I am learning Hibernate");
		
		Student student=new Student();
		student.setStudent_name("Suyog Dhere");
		student.setStudent_email("suyogdhere@gmail.com");
		student.setPhone_number("9881624231");
		student.setCollage_name("Mit-Adt University");
		student.setAbout("I am last year Computer science and engineering student");
		
		certifications certificate=new certifications();
		certificate.setAbout_certification("This is a core java certificate");
		certificate.setCertification_name("Java certificate");
		certificate.setCertification_link("certification//link");
		certificate.setStudent(student);
		
		

		certifications certificate1=new certifications();
		certificate1.setAbout_certification("This is a python certificate");
		certificate1.setCertification_name("python certificate");
		certificate1.setCertification_link("certification//link");
		certificate1.setStudent(student);
		
		
		student.getCertificates().add(certificate);
		student.getCertificates().add(certificate1);
		
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		Session session=sessionFactory.openSession();
	
		
		Transaction transaction=null;
		
		try {
			if(transaction == null) {
				transaction = session.beginTransaction();
				session.persist(student);
				transaction.commit();
				System.out.println("Student saved successfully");
			}	
		}catch(Exception e) {
			if(transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
		}finally {
			session.close();
		}
	}
	
}