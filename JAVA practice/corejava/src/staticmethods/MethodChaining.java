package staticmethods;

public class MethodChaining {
	static int a=20;
	static int b=30;
	public static void sum() {
		int add=a+b;
		System.out.println(add);
	}
	public static void average() {
		int avg=(a+b)/2;
		System.out.println(avg);
		
	} 

	public static void main(String[] args) {
		sum();
		average();

	}

}
