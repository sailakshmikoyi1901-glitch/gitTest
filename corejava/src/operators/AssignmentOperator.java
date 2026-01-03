package operators;

public class AssignmentOperator {
	public void data() {
		int a=45;
		System.out.println(a);
		a+=3;
		System.out.println(a);
		a-=5;
		a*=3;
		a/=8;
		a%=4;
		System.out.println(a);
		}
	public static void main(String[] args) { 
		new AssignmentOperator().data();
	}

}
