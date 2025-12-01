package instance;

public class DemoofInstance1 {
	long l=123457890;
	public long gatLongValue() {
		return l;

	}
	public static void main(String[] args) {
		DemoofInstance1 obj=new DemoofInstance1();
		long result=obj.gatLongValue();
		System.out.println(result);
	}

}
