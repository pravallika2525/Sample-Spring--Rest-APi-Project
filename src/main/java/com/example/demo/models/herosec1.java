package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity

public class herosec1 {
	@Id
	private int id;
	private String h1;
	private String p1;
	private String image;
	private String email;
	private String button;
	private String h21;
	private String h22;
	private String p2;
	private String learn;
	private String icon1;
	private String icon2;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getH1() {
		return h1;
	}
	public void setH1(String h1) {
		this.h1 = h1;
	}
	public String getP1() {
		return p1;
	}
	public void setP1(String p1) {
		this.p1 = p1;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public String getH21() {
		return h21;
	}
	public void setH21(String h21) {
		this.h21 = h21;
	}
	public String getH22() {
		return h22;
	}
	public void setH22(String h22) {
		this.h22 = h22;
	}
	public String getP2() {
		return p2;
	}
	public void setP2(String p2) {
		this.p2 = p2;
	}
	public String getLearn() {
		return learn;
	}
	public void setLearn(String learn) {
		this.learn = learn;
	}
	public String getIcon1() {
		return icon1;
	}
	public void setIcon1(String icon1) {
		this.icon1 = icon1;
	}
	public String getIcon2() {
		return icon2;
	}
	public void setIcon2(String icon2) {
		this.icon2 = icon2;
	}
	public herosec1(int id, String h1, String p1, String image, String email, String button, String h21, String h22,
			String p2, String learn, String icon1, String icon2) {
		super();
		this.id = id;
		this.h1 = h1;
		this.p1 = p1;
		this.image = image;
		this.email = email;
		this.button = button;
		this.h21 = h21;
		this.h22 = h22;
		this.p2 = p2;
		this.learn = learn;
		this.icon1 = icon1;
		this.icon2 = icon2;
	}
	public herosec1() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
