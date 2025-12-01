package nov17_25;

public class EvenorOdd {
	public boolean isEven(int num) {
		if (num % 2==0) {
			return true;
		}
			return false;
		
	}

	public static void main(String[] args) {
		EvenorOdd obj=new EvenorOdd();
		System.out.println("Is 10 even? "+obj.isEven(10));

	}

}
