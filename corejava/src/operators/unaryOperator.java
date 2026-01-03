package operators;

public class unaryOperator {
	public void data() {
		int x=10;
		System.out.println(x);
		x++;
		System.out.println(x++);
		int y=30;
		int c=y++;
		System.out.println(y);
		System.out.println(c);
		int f=1;
		int result=f+f++;
		System.out.println(result);
		int j=3;
		System.out.println(j++ + ++j + j++);
		int k=3;
		System.out.println(k++ + ++k +k -++k - k++);
		}
	public static void main(String[] args) {
		unaryOperator obj=new unaryOperator();
		obj.data();
	}
}


