package operators;

public class Example {
	public void demoOfArthameticOperators() {
	    int a=10;
	    int b=20;
	    System.out.println(a+b);
	    System.out.println(a-b);
	    System.out.println(a*b);
	    System.out.println(a%b);
	    System.out.println(a/b);
	}
	public static void main(String[] args) {
	    Example obj=new Example();
	    obj.demoOfArthameticOperators();
	    String name="hello";
	    String name1="world";
	    System.out.println(name+" "+name1);
	    String name2=name+name1;
	    System.out.println(name2+"!");
	}
}
