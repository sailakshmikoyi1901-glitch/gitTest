package com.college.service;

public class StudentService {
	public double calculateDiscountFee(double fee, double discountPercent ,String department) {
		if(department.equals("IT")) {
			discountPercent= fee-fee*0.10;
			return discountPercent;
		}
		return fee;
		
		
		//Business logic is written in a separate class to keep the code clean, organized, and maintainable by separating core functionality from presentation or data handling, making the application easier to test, reuse, and scale.//

			
			
		
	}

}
