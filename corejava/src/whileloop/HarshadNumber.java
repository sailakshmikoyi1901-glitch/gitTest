package whileloop;

public class HarshadNumber {
	public static boolean method(int num) {
		int temp=num;
		int sum=0;
		while(num!=0) {
			int rem=num%10;
			sum= sum+rem;
			num/=10;
		}
		if(temp%sum==0) {
			return false;
		}return true;
	}
	public static void main(String[] args) {
		System.out.println(method(18)?"harshad number":"!harshad number");

	}

}
