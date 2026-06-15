package com.practice.hiber;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;

import com.practice.hiber.entities.Student;
import com.practice.hiber.util.HibernateUtil;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class StudentService {
	private SessionFactory sessionFactory=HibernateUtil.getSessionFactory();

	
	 public void saveStudent(Student student) {
		 
		 
		   try(Session session= sessionFactory.openSession()){
			   
			   
			   Transaction begintransaction=session.beginTransaction();
			   session.persist(student);
			   begintransaction.commit();
		   }catch(Exception e) {
			  e.printStackTrace(); 
		   }
		  
	 }
	 
	 
	 public Student getById(long studentId) {
		 try(Session session=sessionFactory.openSession()){
			Student student = session.get(Student.class,studentId);
			return student;
		 }catch(Exception e) {
			 e.printStackTrace();
			 return null;
		 }
	 }
	 public Student updateStudent(long studentId,Student student) {
		 try(Session session=sessionFactory.openSession()){
			 Transaction transaction = session.beginTransaction();
			 
			 Student oldStudent=session.get(Student.class, studentId);
			 if(oldStudent != null) {
				  oldStudent.setCollage_name(student.getCollage_name());
				  oldStudent.setStudent_name(student.getStudent_name());
				  oldStudent.setStudent_email(student.getStudent_email());
				  oldStudent.setPhone_number(student.getPhone_number());
				  oldStudent.setAbout(student.getAbout());
				  
				  session.merge(oldStudent);
			 }
			 transaction.commit();
			 return oldStudent;
		 }
	 }
	 
	 public void deleteStudent(long studentId) {
		 try(Session session=sessionFactory.openSession()) {
			 
			 Transaction transaction=session.beginTransaction();
			 Student student=session.get(Student.class, studentId);
			 if(student != null) {
				 session.remove(student);
			 }
			 transaction.commit();
		 }catch(Exception e){
			 
		 }
	 }
	 
	 //HQL/JPA java persistent language
	 //Database independent query
	 //gett all the student using hql
	 
	 public  List<Student>getAllStudentHQL(){
		 try(Session session=sessionFactory.openSession()){
			 String getHQL="From Student";
			Query<Student> query= session.createQuery(getHQL,Student.class);
			return query.list();
		 }
		
	 }
	 
	 
	 //get student by name
	 
	 public Student getStudentByNameHQL(String name) {
		 try(Session session=sessionFactory.openSession()){
			 String  getByNameHQL="FROM Student WHERE name=:studentName";
			 Query<Student>query = session.createQuery(getByNameHQL,Student.class);
			 query.setParameter("studentName", name);
			 return query.uniqueResult();
		 }
	 }
	//criteria api:More complex way to performing operations
	 public List<Student>getStudentByCollageCriteria(String collage){
		 
		 try(Session session=sessionFactory.openSession()){
			 
		HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
		CriteriaQuery<Student> query = criteriaBuilder.createQuery(Student.class);
		Root<Student> root = query.from(Student.class);
		query.select(root).where(criteriaBuilder.equal(root.get("collage"),collage));
		Query<Student> query2 = session.createQuery(query);
		return query2.getResultList();
		 }
	 }
	 
	 //pagenation using HQL
	 
	 public List<Student>getStudentWithPagination(int pageNo,int pageSize){
		 try(Session session=sessionFactory.openSession()){
			 
			 String pagiQuery="From Student";
			 Query<Student> query = session.createQuery("",Student.class);
			 query.setFirstResult((pageNo-1)*pageSize);
			 query.setMaxResults(pageSize);
			 return query.list();
			 
		 }
	 }
}





