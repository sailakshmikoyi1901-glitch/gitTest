package operators;

public class BitwiseOperator {
	public static void main(String[] args) {
		byte a=5;
		byte b=3;
		System.out.println(a&b);
		int e=4;
		System.out.println(e & ++e);
		int f=5;
		System.out.println(~f);
		f=-6;
		System.out.println(~f);
		System.out.println(12 << 2);
		System.out.println(12 >> 2);
		System.out.println(5/3);
	}

}
