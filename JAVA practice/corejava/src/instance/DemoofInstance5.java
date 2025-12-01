package instance;

public class DemoofInstance5 {
	boolean b=false;
	public boolean gatBooleanValue() {
		return b;
	}

	public static void main(String[] args) {
		DemoofInstance5 obj=new DemoofInstance5();
		boolean result=obj.b;
		System.out.println(result);

	}

}
