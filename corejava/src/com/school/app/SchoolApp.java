package com.school.app;

import com.school.management.School;
import com.school.staff.Principal;

public class SchoolApp {

	public static void main(String[] args) {
		School obj=new School();
		Principal obj1=new Principal();
		obj.setName("Sai");
		obj.setLocation("Ongole");
		obj.showSchoolInfo();
		System.out.println("-----------------------------");
		obj1.setPrincipalName("Rahul");
		obj1.setExperienceYears(5);
		obj1.showPrincipalInfo();
		
	}

}
