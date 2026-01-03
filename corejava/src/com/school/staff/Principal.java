package com.school.staff;

public class Principal {
	private String principalName;
	private int experienceYears;
	
	public String getPrincipalName() {
		return principalName;
	}
	public int getExperienceYears() {
		return experienceYears;
	}
	public void setPrincipalName(String principalName) {
		this.principalName = principalName;
	}
	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}
	public void showPrincipalInfo() {
		System.out.println("principal name:" + principalName );
		System.out.println("experience years:" + experienceYears);
	}
	

}
