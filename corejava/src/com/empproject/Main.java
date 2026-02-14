package com.empproject;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Employee Name: " );
		String name=sc.nextLine();
		System.out.println("Enter Employee ID: " );
		String id=sc.nextLine();
		System.out.println("Enter Employee Department: ");
		String dept=sc.nextLine();
		System.out.println("Enter Project Name: ");
		String prname=sc.nextLine();
		System.out.println("Enter Project Role: ");
		String role=sc.nextLine();
		int[] scores=new int[3];
		System.out.println("Enter 3 Monthly Performance Scores: ");
		for(int i=0; i<scores.length; i++) {
			System.out.println("month:"+ (i+1));
			scores[i]=sc.nextInt();
			
		}
		
		ProjectEmployee emp=new ProjectEmployee(name, id, dept, prname, role, scores);
		boolean option=true;
		do {
			System.out.println("--Menu--");
			System.out.println("1. Update Project Role");
			System.out.println("2. Update Project Name");
			System.out.println("3. View Employee Profile");
			System.out.println("4. View Average Performance");
			System.out.println("5.Exit");
			System.out.println("Enter choice: ");
			int menu=sc.nextInt();
			sc.nextLine();
		
			switch(menu) {
			case 1:
				System.out.println("Enter new project name:");
				String newProjectName=sc.nextLine();
				emp.updateProjectName(newProjectName);
				break;
			case 2:
				System.out.println("Enter new project role:");
				String newrole=sc.nextLine();
				emp.updateProjectName(newrole);
				break;
			case 3:
				emp.viewEmployeeProfile();
				break;
			case 4:
                System.out.println(Arrays.toString(scores));
				
				int sum=0;
				for(int i:scores) {
					sum+=i;
					
				}
				System.out.println("average performance:"+(sum/3));
				break;
			case 5:
				System.out.println("thank you");
				option=false;
			default:
				System.out.println("please enter valid option");
			}
			
		}while(option); 
			
		sc.close();

	}

}
