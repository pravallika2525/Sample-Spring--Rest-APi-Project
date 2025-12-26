package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity

public class navbar {
	@Id
  private int id;
	private String logo;
	private String home;
	private String contact;
	private String blog;
	private String support;
	private String about;
	private String button;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLogo() {
		return logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}
	public String getHome() {
		return home;
	}
	public void setHome(String home) {
		this.home = home;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getBlog() {
		return blog;
	}
	public void setBlog(String blog) {
		this.blog = blog;
	}
	public String getSupport() {
		return support;
	}
	public void setSupport(String support) {
		this.support = support;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public navbar(int id, String logo, String home, String contact, String blog, String support, String about,
			String button) {
		super();
		this.id = id;
		this.logo = logo;
		this.home = home;
		this.contact = contact;
		this.blog = blog;
		this.support = support;
		this.about = about;
		this.button = button;
	}
	public navbar() {
		super();
		// TODO Auto-generated constructor stub
	}

}
