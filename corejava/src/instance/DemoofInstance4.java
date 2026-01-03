package instance;

public class DemoofInstance4 {
	char ch='k';
	public char gatCharValue() {
		return ch;
		
	}

	public static void main(String[] args) {
		DemoofInstance4 obj=new DemoofInstance4();
		char result=obj.ch;
		System.out.println(result);
	}

}
