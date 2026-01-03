package nov18_25;

public class Division {
	public boolean isDivisible(int num) {
		if(num%5==0 && num%11==0) {
			return true;
		}
		return false;
	}


	public static void main(String[] args) {
		Division obj=new Division();
		System.out.println(obj.isDivisible(15));

	}

}
