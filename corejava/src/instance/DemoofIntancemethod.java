package instance;

public class DemoofIntancemethod {
	int a=190104;
	public int gatIntValue() {
		return a;
	}

	public static void main(String[] args) {
		DemoofIntancemethod obj=new DemoofIntancemethod();
		int result=obj.gatIntValue();
		System.out.println(result);

	}

}
