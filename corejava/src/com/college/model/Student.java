package com.college.model;

public class Student {
	private int studentId;
	private String department;
	private String courseName;
	
	public Student(int studentId, String department, String courseName) {
		this.studentId=studentId;
		this.department=department;
		this.courseName=courseName;
		
		
	}
	//Fields are kept private to protect data from direct access and prevent unwanted or invalid changes.//
	//Getters and setters are used to provide controlled, safe access to those fields, allowing validation, read-only/write-only access, and better maintainability.//


	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public void studentDetails() {
		System.out.println("studentid:"+studentId);
		System.out.println("department:"+department);
		System.out.println("coursename:"+courseName);
		
	}

}
