package com.company.app;

import com.company.hr.Employee;
import com.company.admin.Department;

public class CompanyApp {

	public static void main(String[] args) {
		Employee obj=new Employee();
		Department obj1=new Department();
		obj.setId(201);
		obj.setName("sai");
		obj.setSalary(100000.0);
		obj.showEmployeeDetails();
		System.out.println("=============================");
		obj1.setDeptId(345);
		obj1.setDeptName("SD");
		obj1.showDepartmentDetails();
	}

}
