package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class footermodel {
@Id
	private int id;
	private String h2;
	private String button;
	private String products;
	private String solution;
	private String company;
	private String links;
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
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public String getProducts() {
		return products;
	}
	public void setProducts(String products) {
		this.products = products;
	}
	public String getSolution() {
		return solution;
	}
	public void setSolution(String solution) {
		this.solution = solution;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getLinks() {
		return links;
	}
	public void setLinks(String links) {
		this.links = links;
	}
	public footermodel(int id, String h2, String button, String products, String solution, String company,
			String links) {
		super();
		this.id = id;
		this.h2 = h2;
		this.button = button;
		this.products = products;
		this.solution = solution;
		this.company = company;
		this.links = links;
	}
	public footermodel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
