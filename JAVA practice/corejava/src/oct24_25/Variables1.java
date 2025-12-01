package oct24_25;

public class Variables1 {
	public static int i1=0;
	static int i2=40;
	public static int math1(int a, int b) {
		System.out.println(a+b);
		return math2(i1+10);
	}
	public static int math2(int x) {
		int i1=50;
		return x;
	}

	public static void main(String[] args) {
		System.out.println(math1(20,40));
		System.out.println(i1);
	}

}
