package com;

import java.util.Scanner;
import customexception.InvaildChoiceException;

public class StudentManagementSystemMainClass {

	private static void displaymenu() {
		System.out.println("1->To Add Student\n2->To Remove Student\n3->To Remove All Students\n4->To Display Student");
		System.out.println("5->To Display All Students\n6->To Update Student\n7->To Count Students\n8->To Sort Students");
		System.out.println("9->To Exit From Student Database Management System Project");
	}
	public static void main(String[] args) {

		System.out.println("Welcome to Student Database Management System Project");
		System.out.println("-----------------------------------------------------");
		StudentManagementSystem sms=new StudentManagementSystemImpl();

		Scanner s=new Scanner(System.in);
		
		//Infinite Loop
		while(true) {

			displaymenu();

			System.out.println("Enter Your Choice");

			int choice=s.nextInt();

			switch (choice) {
			case 1:sms.addStudent();
			break;
			case 2:sms.removeStudent();
			break;
			case 3:sms.removeAllStudent();
			break;
			case 4:sms.displayStudent();;
			break;
			case 5:sms.displayAllStudents();
			break;
			case 6:sms.updateStudent();
			break;
			case 7:sms.countStudent();
			break;
			case 8:sms.sortStudent();
			break;
			case 9:
				System.out.println("Thank You");
				System.exit(0); //Terminates the JVM
			default:
				try {
					throw new InvaildChoiceException(choice+" Is a invalid choice");
				}
				catch(Exception e) {
					System.out.println(e.getMessage());
				}
				break;
			}
			System.out.println("-----------------------------------------------------");
		}
	}
}
