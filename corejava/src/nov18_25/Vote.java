package nov18_25;

public class Vote {
	public String Age(int age) {
		if(age>=18) {
			return "eligible";
		}else {
			return "not eligible";
		}
	}

	public static void main(String[] args) {
		Vote obj=new Vote();
		System.out.println(obj.Age(10));

	}

}
