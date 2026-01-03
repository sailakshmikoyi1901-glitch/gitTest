package operators;

public class RelationalOperator {
	public void data() {
		int a=10;
		int b=20;
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a==b);
		System.out.println(a!=b);
		}
	public static void main(String[] args) {
		RelationalOperator obj= new RelationalOperator();
		obj.data();
		System.out.println("Hello" != "World");
		System.out.println("Hello" == "Hello");
		System.out.println("Hello" == "hello");
		String s1="Hello";
		String s2="hello";
		System.out.println(s1 == s2);
	}
}


