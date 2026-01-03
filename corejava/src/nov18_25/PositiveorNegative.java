package nov18_25;

public class PositiveorNegative {
	public String checkNumber(int num) {
		if(num>0) {
			return "positive";
		}else {
			return "negative";
		}
	}

	public static void main(String[] args) {
		PositiveorNegative obj=new PositiveorNegative ();
		System.out.println(obj.checkNumber(40));
	}

}
