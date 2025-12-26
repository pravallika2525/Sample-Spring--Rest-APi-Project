package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class faqmodel {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String h2;
	private String p1;
	private String p2;
	private int i1;
	private int i2;
	private int i3;
	private int i4;
	private int i5;
	private int i6;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getH2() {
		return h2;
	}
	public void setH2(String h2) {
		this.h2 = h2;
	}
	public String getP1() {
		return p1;
	}
	public void setP1(String p1) {
		this.p1 = p1;
	}
	public String getP2() {
		return p2;
	}
	public void setP2(String p2) {
		this.p2 = p2;
	}
	public int getI1() {
		return i1;
	}
	public void setI1(int i1) {
		this.i1 = i1;
	}
	public int getI2() {
		return i2;
	}
	public void setI2(int i2) {
		this.i2 = i2;
	}
	public int getI3() {
		return i3;
	}
	public void setI3(int i3) {
		this.i3 = i3;
	}
	public int getI4() {
		return i4;
	}
	public void setI4(int i4) {
		this.i4 = i4;
	}
	public int getI5() {
		return i5;
	}
	public void setI5(int i5) {
		this.i5 = i5;
	}
	public int getI6() {
		return i6;
	}
	public void setI6(int i6) {
		this.i6 = i6;
	}
	public faqmodel(int id, String h2, String p1, String p2, int i1, int i2, int i3, int i4, int i5, int i6) {
		super();
		this.id = id;
		this.h2 = h2;
		this.p1 = p1;
		this.p2 = p2;
		this.i1 = i1;
		this.i2 = i2;
		this.i3 = i3;
		this.i4 = i4;
		this.i5 = i5;
		this.i6 = i6;
	}
	public faqmodel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
