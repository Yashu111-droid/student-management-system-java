package com;

public class Student {

	private String id;
	private String name;
	private int age;
	private double marks;
	private static int count=101;

	public Student(String name, int age, double marks) {
		this.id ="RCA"+count;
		count++;
		this.name = name;
		this.age = age;
		this.marks = marks;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getMarks() {
		return marks;
	}

	@Override
	public String toString() {
		return "Id: " + id + " | Name: " + name + " | Age: " + age + " | Marks: " + marks;
	}
}
