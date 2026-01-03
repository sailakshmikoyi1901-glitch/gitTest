package instance;

public class DemoofIntance {
	short s=500;
	public short gatShortValue() {
		
		return s;
	}

	public static void main(String[] args) {
          DemoofIntance obj=new DemoofIntance();		
          short result=obj.gatShortValue();
          System.out.println(result);
	}

}
