package staticmethods;

public class MarksCalculation {
	static int sub1=85;
	static int sub2=90;
	static int sub3=80;
	public static void totalMarks() {
		int total=sub1+sub2+sub3;
		System.out.println(total);
	}
	public static void averageMarks() {
		int avg=(sub1+sub2+sub3)/2;
		System.out.println(avg);
	}

	public static void main(String[] args) {
		totalMarks();
		averageMarks();
		

	}

}
