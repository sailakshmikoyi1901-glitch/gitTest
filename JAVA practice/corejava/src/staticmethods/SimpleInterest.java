package staticmethods;

public class SimpleInterest {
	static int principal=5000;
	static int rate=5;
	static int time=2;
	public static void calculateInterest() {
		int formula=principal*rate*time/100;
		System.out.println(formula);
	}

	public static void main(String[] args) {
		calculateInterest();
	}

}
