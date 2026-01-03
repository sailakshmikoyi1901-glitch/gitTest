package nov17_25;

public class PositiveorNegative {	
	public String checkNumber(int num) {
		if(num>0){
			return "positive";
		}
		if(num<0){
			return "negative";
		}
		    return "zero";	
	}

	public static void main(String[] args) {
		PositiveorNegative obj=new PositiveorNegative();
		System.out.println("Check -5: "+obj.checkNumber(30));

	}

}
