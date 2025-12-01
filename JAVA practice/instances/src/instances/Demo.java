package instances;

public class Demo {
	boolean b;
	int i;
	String st;
	public String gatData(boolean b1, int i1, String st1) {
		b=b1;
		i=i1;
		st=st1;
		return "successfully updated";
		
	}

	public static void main(String[] args) {
		Demo obj1=new Demo();
		Demo obj2=new Demo();
		
		obj1.gatData(true, 45, "Java");
		obj2.gatData(false, 56, "spring");
	System.out.println(obj1.st + " " +obj2.st);
		

	}

}
