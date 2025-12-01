package nov18_25;

public class EvenorOdd {
	public String isEven(int num) {
		if(num%2==0) {
			return "even";
		}else {
			return "odd";
		}
	}

	public static void main(String[] args) {
		EvenorOdd obj=new EvenorOdd();
		System.out.println(obj.isEven(20));

	}

}
