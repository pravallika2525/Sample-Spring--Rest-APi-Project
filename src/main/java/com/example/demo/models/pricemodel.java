package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class pricemodel {
	@Id
private int id;
private String h21;
private String p1;
private String h22;
private String p2;
private String pro;
private String app;
private String web;
private String inter;
private String p31;
private String p32;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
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
public String getPro() {
	return pro;
}
public void setPro(String pro) {
	this.pro = pro;
}
public String getApp() {
	return app;
}
public void setApp(String app) {
	this.app = app;
}
public String getWeb() {
	return web;
}
public void setWeb(String web) {
	this.web = web;
}
public String getInter() {
	return inter;
}
public void setInter(String inter) {
	this.inter = inter;
}
public String getP31() {
	return p31;
}
public void setP31(String p31) {
	this.p31 = p31;
}
public String getP32() {
	return p32;
}
public void setP32(String p32) {
	this.p32 = p32;
}
public pricemodel(int id, String h21, String p1, String h22, String p2, String pro, String app, String web,
		String inter, String p31, String p32) {
	super();
	this.id = id;
	this.h21 = h21;
	this.p1 = p1;
	this.h22 = h22;
	this.p2 = p2;
	this.pro = pro;
	this.app = app;
	this.web = web;
	this.inter = inter;
	this.p31 = p31;
	this.p32 = p32;
}
public pricemodel() {
	super();
	// TODO Auto-generated constructor stub
}
}
