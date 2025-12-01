package nov8_25javatest;

public class MethodReturning {
	int a;
	int b;
	public int getresult() {
		return a+b;
	}
	public static void main(String[] args) {
		MethodReturning obj=new MethodReturning();
		obj.a=10;
		obj.b=5;
		System.out.println(obj.getresult());

	}

}
