package com.practice.hiber.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Student")
public class Student{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private double student_id;
	
	@Column(name="student_name",length=50,unique=true,nullable=true)
	private String student_name;
	
	@Column(name="student_email",length=50,unique=true,nullable=true)
	private String student_email;
	
	@Column(name="Phone_number",length=50,unique=true,nullable=true)
	private String Phone_number;
	
	@Column(name="collage_name",length=50,nullable=true)
	private String collage_name;
	
	@Lob
	private String About;
	
	@OneToMany(mappedBy="student",fetch=FetchType.LAZY,cascade=CascadeType.ALL,orphanRemoval = true)
	private List<certifications> certificates=new ArrayList<>();

	public double getStudent_id() {
		return student_id;
	}

	public void setStudent_id(double student_id) {
		this.student_id = student_id;
	}

	public String getStudent_name() {
		return student_name;
	}

	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}

	public String getStudent_email() {
		return student_email;
	}

	public void setStudent_email(String student_email) {
		this.student_email = student_email;
	}

	public String getPhone_number() {
		return Phone_number;
	}

	public void setPhone_number(String phone_number) {
		Phone_number = phone_number;
	}

	public List<certifications> getCertificates() {
		return certificates;
	}

	public void setCertificates(List<certifications> certificates) {
		this.certificates = certificates;
	}

	public String getCollage_name() {
		return collage_name;
	}

	public void setCollage_name(String collage_name) {
		this.collage_name = collage_name;
	}

	public String getAbout() {
		return About;
	}

	public void setAbout(String about) {
		About = about;
	}
	
}