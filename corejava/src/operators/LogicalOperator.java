package operators;

public class LogicalOperator {
	public void data() {
		System.out.println( 10 >= 30 && 10 <= 30 ) ;
		int a = 1;
		System.out.println(false && ++a == 2);
		System.out.println(a);
		System.out.println(true && false && false);
		System.out.println(true == true || false == false);
		System.out.println(true || false || false);
		System.out.println((true || true) && false);
		int x = 30;
		System.out.println((false || + x ==x++)&&(x++==++x)) ;
		System.out.println(x);
	} 
	public static void main(String[] args) {
		LogicalOperator obj1=new LogicalOperator();
		LogicalOperator obj2= new LogicalOperator();
		obj1.data();
		System.out.println(obj1== obj2 || "hello"=="hello");
		int y = 4;
		System.out.println(!(y++ == ++y+y)&&(y++ == ++y)||(--y == ++y));
		System.out.println(y);
	}

}
