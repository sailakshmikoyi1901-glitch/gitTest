package nov17_25;

public class Greater {
	public int findGreater(int num1, int num2) {
		if(num1>num2) {
			return num1;
		}
		return num2;
	}

	public static void main(String[] args) {
		Greater obj=new Greater();
		System.out.println("Greater number (10, 25): " + obj.findGreater(10, 25));

	}

}
