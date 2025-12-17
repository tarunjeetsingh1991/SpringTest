package com.test;

public class StudentModel 
{
	int id;
	String name, description;
	double marks;
	public StudentModel(int id, String name, String description, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.marks = marks;
	}
	public StudentModel() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "StudentModel [id=" + id + ", name=" + name + ", description=" + description + ", marks=" + marks + "]";
	}
	
	
}
