package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class servicesec2model {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String image1;
	private String h21;
	private String p1;
	private String learn;
	private String h22;
	private String image2;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getImage1() {
		return image1;
	}
	public void setImage1(String image1) {
		this.image1 = image1;
	}
	public String getH21() {
		return h21;
	}
	public void setH21(String h21) {
		this.h21 = h21;
	}
	public String getP1() {
		return p1;
	}
	public void setP1(String p1) {
		this.p1 = p1;
	}
	public String getLearn() {
		return learn;
	}
	public void setLearn(String learn) {
		this.learn = learn;
	}
	public String getH22() {
		return h22;
	}
	public void setH22(String h22) {
		this.h22 = h22;
	}
	public String getImage2() {
		return image2;
	}
	public void setImage2(String image2) {
		this.image2 = image2;
	}
	public servicesec2model(int id, String image1, String h21, String p1, String learn, String h22, String image2) {
		super();
		this.id = id;
		this.image1 = image1;
		this.h21 = h21;
		this.p1 = p1;
		this.learn = learn;
		this.h22 = h22;
		this.image2 = image2;
	}
	public servicesec2model() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
