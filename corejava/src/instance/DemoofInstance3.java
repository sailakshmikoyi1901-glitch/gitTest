package instance;

public class DemoofInstance3 {
	double d=6;
	public double gatDoubleValue() {
		return d;
	} 

	public static void main(String[] args) {
		DemoofInstance3 obj=new DemoofInstance3();
		double result=obj.d;
		System.out.println(result);
		
	}

}
