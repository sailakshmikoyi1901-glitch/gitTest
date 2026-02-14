package com.empproject;

import java.util.Arrays;

class Employee {
	String employeename;
	String employeeID;
	String department;
	
	public Employee(String employeename, String employeeID, String department) {
		this.employeename = employeename;
		this.employeeID = employeeID;
		this.department = department;
	}
	
}
class ProjectEmployee extends Employee{
	String projectname;
	String role;
	int[] scores=new int[3];
	
	public ProjectEmployee(String employeename, String employeeID, String department, String projectname, String role,
			int[] scores) {
		super(employeename, employeeID, department);
		this.projectname = projectname;
		this.role = role;
		this.scores = scores;
	}
	public void updateProjectRole(String role) {
		if(role==null||role.equals(" ")) {
			System.out.println("please enter valid role");
		}
		else {
			this.role=role;
		}
	}
	public void updateProjectName(String projectname) {
		if(projectname==null||projectname.equals(" ")) {
			System.out.println("please enter valid project name");
		}
		else {
			this.projectname=projectname;
		}
	}
	public void viewEmployeeProfile() {
		System.out.println("name:"+employeename);
		System.out.println("employee id:"+employeeID);
		System.out.println("department:"+department);
		System.out.println("project name:"+projectname);
		System.out.println("project role:"+role);
		System.out.println("performance scores:"+(Arrays.toString(scores)));
		
	}
	
	
}



