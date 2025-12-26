package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity

public class servicesec1model {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		private String image1;
		private String h21;
		private String p1;
		private String learn;
		private String h22;
		private String p21;
		private String p22;
		private String p23;
		private String p24;
		private String p25;
		private String p26;
		private String h23;
		private String p3;
		private String getapp;
		private String howwork;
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
		public String getP21() {
			return p21;
		}
		public void setP21(String p21) {
			this.p21 = p21;
		}
		public String getP22() {
			return p22;
		}
		public void setP22(String p22) {
			this.p22 = p22;
		}
		public String getP23() {
			return p23;
		}
		public void setP23(String p23) {
			this.p23 = p23;
		}
		public String getP24() {
			return p24;
		}
		public void setP24(String p24) {
			this.p24 = p24;
		}
		public String getP25() {
			return p25;
		}
		public void setP25(String p25) {
			this.p25 = p25;
		}
		public String getP26() {
			return p26;
		}
		public void setP26(String p26) {
			this.p26 = p26;
		}
		public String getH23() {
			return h23;
		}
		public void setH23(String h23) {
			this.h23 = h23;
		}
		public String getP3() {
			return p3;
		}
		public void setP3(String p3) {
			this.p3 = p3;
		}
		public String getGetapp() {
			return getapp;
		}
		public void setGetapp(String getapp) {
			this.getapp = getapp;
		}
		public String getHowwork() {
			return howwork;
		}
		public void setHowwork(String howwork) {
			this.howwork = howwork;
		}
		public String getImage2() {
			return image2;
		}
		public void setImage2(String image2) {
			this.image2 = image2;
		}
		public servicesec1model(int id, String image1, String h21, String p1, String learn, String h22, String p21,
				String p22, String p23, String p24, String p25, String p26, String h23, String p3, String getapp,
				String howwork, String image2) {
			super();
			this.id = id;
			this.image1 = image1;
			this.h21 = h21;
			this.p1 = p1;
			this.learn = learn;
			this.h22 = h22;
			this.p21 = p21;
			this.p22 = p22;
			this.p23 = p23;
			this.p24 = p24;
			this.p25 = p25;
			this.p26 = p26;
			this.h23 = h23;
			this.p3 = p3;
			this.getapp = getapp;
			this.howwork = howwork;
			this.image2 = image2;
		}
		public servicesec1model() {
			super();
			// TODO Auto-generated constructor stub
		}
		
	}

