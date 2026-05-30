package com.tracker.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BMI_Record 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	private int age;
	private double height;
	private double weight;
	private String gender;
	private double bmi;
	private String category;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getBmi() {
		return bmi;
	}
	public void setBmi(double bmi) {
		this.bmi = bmi;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	@Override
	public String toString() {
		return "BMI_Record [id=" + id + ", age=" + age + ", height=" + height + ", weight=" + weight + ", gender="
				+ gender + ", bmi=" + bmi + ", category=" + category + "]";
	}
	public BMI_Record(int id, int age, double height, double weight, String gender, double bmi, String category) {
		super();
		this.id = id;
		this.age = age;
		this.height = height;
		this.weight = weight;
		this.gender = gender;
		this.bmi = bmi;
		this.category = category;
	}
	public BMI_Record() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
