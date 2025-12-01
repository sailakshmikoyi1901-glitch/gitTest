package instance;

public class DemoofInstance2 {
	float f=5;
	public float gatFloatValue() {
		return f;
	}

	public static void main(String[] args) {
		DemoofInstance2 obj=new DemoofInstance2();
		float result=obj.f;
        System.out.println(result);
	}

}
