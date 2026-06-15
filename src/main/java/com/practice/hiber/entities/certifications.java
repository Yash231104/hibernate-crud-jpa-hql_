package com.practice.hiber.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="student_certification")
public class certifications{
	
	
	public double getCertification_id() {
		return certification_id;
	}

	public void setCertification_id(double certification_id) {
		this.certification_id = certification_id;
	}

	public String getCertification_name() {
		return certification_name;
	}

	public void setCertification_name(String certification_name) {
		this.certification_name = certification_name;
	}

	public String getAbout_certification() {
		return about_certification;
	}

	public void setAbout_certification(String about_certification) {
		this.about_certification = about_certification;
	}

	public String getCertification_link() {
		return certification_link;
	}

	public void setCertification_link(String certification_link) {
		this.certification_link = certification_link;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private double certification_id;
	
	
	private String certification_name;
	
	private String about_certification;
	
	private String certification_link;

	@ManyToOne
	@JoinColumn(name="student_id")
    private Student student;
}