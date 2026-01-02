package com;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import customexception.InvaildChoiceException;
import customexception.StudentNotFoundException;
import sortinglogic.StudentAgeComparator;
import sortinglogic.StudentIdComparator;
import sortinglogic.StudentMarksComparator;
import sortinglogic.StudentNameComparator;

public class StudentManagementSystemImpl implements StudentManagementSystem{

	Scanner scan=new Scanner(System.in);
	Map<String,Student> db=new LinkedHashMap<String, Student>();
	
	private static void sort(String order,List<Student> l) {
		if(order.equals("A")) {
			for(Student std:l) {
				System.out.println(std);
			}
		}
		else if(order.equals("D")) {
			Collections.reverse(l);
			for(Student std:l) {
				System.out.println(std);
			}
		}
		else {
			try {
				throw new InvaildChoiceException("Invaild Choice");
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	@Override
	public void addStudent() {
		System.out.println("Enter name of the student: ");
		String name=scan.next();
		System.out.println("Enter age of the Student: ");
		int age=scan.nextInt();
		System.out.println("Enter marks of the student: ");
		double marks=scan.nextDouble();
		Student std=new Student(name, age, marks);

		db.put(std.getId(),std);
		System.out.println("Your Student Id is: "+std.getId());
		System.out.println("Student Record Added Successfully");
	}

	@Override
	public void removeStudent() {

		System.out.println("Enter Student Id To Delete: ");
		String id=scan.next().toUpperCase();

		if(db.containsKey(id)) {
			db.remove(id);
			System.out.println(id+" Student Record Deleted SuccessFully");
		}
		else {
			try {
				throw new StudentNotFoundException("Student Not Found In The Given Id");
			}
			catch(StudentNotFoundException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	@Override
	public void removeAllStudent() {

		System.out.println("Student Record Before Removing: "+db.size());
		db.clear();	
		System.out.println("Student Record After Removing: "+db.size());
	}

	@Override
	public void displayStudent() {
		System.out.println("Enter Student id: ");
		String id=scan.next().toUpperCase();

		if(db.containsKey(id)) {
			System.out.println("Student Record Found");
			Student std=db.get(id); //Getting Student Object Using Id
			System.out.println("Name: "+std.getName()+" Age: "+std.getAge()+"  Marks: "+std.getMarks());
		}
		else {
			try {
				throw new StudentNotFoundException("No Student Record Found For the Given  Id");
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

	@Override
	public void displayAllStudents() {
		Set<String> key=db.keySet();

		if(!db.isEmpty()) {  //if(db.size !=0) {
			System.out.println("Student Details Are As Follows: ");
			System.out.println("--------------------------------");
			for(String k:key) { 
				System.out.println(db.get(k));
			}
		}
		else {
			try {
				throw new StudentNotFoundException("Not Records Are There");
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}

	}

	@Override
	public void updateStudent() {
		System.out.println("Enter Id to Update Student Details: ");
		String id=scan.next().toUpperCase();

		if(db.containsKey(id)) {
			Student std=db.get(id);

			System.out.println("Stduent Found In the Given Id");
			System.out.println("------------------------------");
			System.out.println("1->To Update Name");
			System.out.println("2->To Update Age");
			System.out.println("3->TO Update Marks");
			System.out.println("4->To Update All");
			System.out.println("0->To Exit From Update");
			System.out.println("Enter Choice:");

			int choice=scan.nextInt();
			switch(choice) {
			case 1: 
				System.out.println("Enter Name: ");
				String name=scan.next();
				std.setName(name);
				System.out.println("Updated Successfully");
				break;
			case 2:
				System.out.println("Enter Age: ");
				int age=scan.nextInt();
				std.setAge(age);
				System.out.println("Updated Successfully");
				break;
			case 3:System.out.println("Enter Marks: ");
			double marks=scan.nextDouble();
			std.setMarks(marks);
			System.out.println("Updated Successfully");
			break;
			case 4:
				System.out.println("Enter Name: ");
				String name2=scan.next();
				std.setName(name2);
				System.out.println("Enter Age: ");
				int age2=scan.nextInt();
				std.setAge(age2);
				System.out.println("Enter Marks: ");
				double marks2=scan.nextDouble();
				std.setMarks(marks2);
				System.out.println("Updated Successfully");
				break;
			case 0:System.out.println("Exit From Update Table");
			System.exit(0);
			default:
				try {
					throw new InvaildChoiceException("Invalid Id");
				}
				catch(InvaildChoiceException e) {
					System.out.println(e.getMessage());
				}
			}
		}
		else {
			try {
				throw new StudentNotFoundException("Student Not Found In the Given Id");
			}
			catch (StudentNotFoundException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	@Override
	public void countStudent() {
		System.out.println("Number Of Student Records: "+db.size());
	}

	@Override
	public void sortStudent() {
		List<Student> l=new ArrayList<Student>();

		Set<String> s=db.keySet();

		for(String key:s) {
			l.add(db.get(key));
		}

		System.out.println("1->Sort By Id\n2->Sort By Name\n3->Sort By Age\n4->Sort By Marks\n0->Exit From Sort");
		System.out.println("Enter Your Choice:");
		int choice=scan.nextInt();

		System.out.println("A->Ascendong\nD->For Decending");
		String order=scan.next().toUpperCase();
		switch(choice) {
		case 1:

			Collections.sort(l,new StudentIdComparator());
			System.out.println("Sorted By Id");
			sort(order, l);
			break;
		case 2:
			Collections.sort(l,new StudentNameComparator());
			System.out.println("Sorted By Name");
			sort(order, l);
			break;
		case 3:
			Collections.sort(l,new StudentAgeComparator());
			System.out.println("Sorted By Age");
			sort(order, l);
			break;
		case 4:Collections.sort(l,new StudentMarksComparator());
			System.out.println("Sorted By Marks");
			sort(order, l);
		break;
		default:
			try {
				throw new InvaildChoiceException("Invalid Choice");
			}
			catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}
}
