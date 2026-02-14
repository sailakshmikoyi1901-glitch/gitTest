package com.arrays;

public class Arrayprime {
	
	public static boolean isPrime(int num) {
		if(num <= 1) {
			return false;
		}else {
			for(int i=2; i* i<=num;i++) {
				if(num%i ==0) {
					System.out.println(num);
					
				}
			}return true;
		}	
	}

	public static void main(String[] args) {
		int []arr=Array.getData();
		for(int ele:arr) {
			if(isPrime(ele)) {
				System.out.println(ele);
			}
		}
	}

}
