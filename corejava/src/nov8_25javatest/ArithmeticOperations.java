package nov8_25javatest;

public class ArithmeticOperations {
	int a;
	int b;
	public void arithOperations(int a,int b) {
		int add=a+b;
		System.out.println(add);
		int sub=a-b;
		System.out.println(sub);
		int multi=a*b;
		System.out.println(multi);
		int div=a/b;
		System.out.println(div);
		int mod=a%b;
		System.out.println(mod);
	}

	public static void main(String[] args) {
		ArithmeticOperations obj=new ArithmeticOperations();
		obj.arithOperations(10,20);
	}

}
