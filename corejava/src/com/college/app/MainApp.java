package com.college.app;

import com.college.model.*;
import com.college.service.*;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student name:");
		String Name = sc .nextLine();
		System.out.println("Enter student age:");
		int Age= sc .nextInt();
		System.out.println("Enter student contactnumer:");
		long contactnumber = sc .nextLong();
		Person pr=new Person(Name, Age, contactnumber);
		System.out.println("Enter studentid: ");
		int Studentid = sc .nextInt();
		System.out.println("Enter department:");
		String Department = sc .next();
		System.out.println("Enter course name:");
		String coursename = sc .next();
		Student st=new Student(Studentid, Department, coursename);
		System.out.println("Enter course code:");
		int coursecode = sc .nextInt();
		System.out.println("Enter course title:");
		String coursetitle = sc .next();
		System.out.println("Enter course fee:");
		double coursefee = sc .nextDouble();
		Course cs=new Course(coursecode, coursetitle, coursefee);
		StudentService ss=new StudentService();
		System.out.println("---Student Details---");
		System.out.println("Name:"+pr.getName());
		System.out.println("Age:"+pr.getAge());
		System.out.println("Contact:"+pr.getContactNumber());
		System.out.println("Student Id:"+st.getStudentId());
		System.out.println("Dapartment:"+st.getDepartment());
		System.out.println("Course Name:"+st.getCourseName());
		System.out.println("Course Title:"+cs.getCourseTitle());
		System.out.println("Original Fee:"+cs.getCourseFee());
		double discountPercent= ss.calculateDiscountFee(coursefee, coursefee, Department);
		double discount = coursefee - discountPercent;
		System.out.println("Discount Applied:"+ discount);
		System.out.println("Final Payable Fee: " + ss.calculateDiscountFee(coursefee, coursefee, Department));
		
		sc.close();
	// Scanner is used instead of hard-coded values to accept dynamic user input at runtime, making programs more flexible, reusable, and realistic for real-world applications.//


	}

}


//1. Encapsulation is wrapping data and methods together and restricting direct access using private fields and getters/setters; it is used to protect class data in this assignment.

//2. We created a Person parent class to store common properties and reuse them in child classes like Student.

//3. Inheritance reduces code duplication by allowing child classes to reuse code from the parent class instead of rewriting it.

//4. We should not hard-code values because programs need dynamic input to be flexible, reusable, and realistic.

//5. Project structure is important in Java to keep code organized, maintainable, and easy to scale.//
