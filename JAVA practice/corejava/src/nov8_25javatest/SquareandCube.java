package nov8_25javatest;

public class SquareandCube {
	int a;
	public int getsquare() {
		return a*a;
	}
	public int getcube() {
		return a*a*a;
	}

	public static void main(String[] args) {
		SquareandCube obj=new SquareandCube();
		obj.a=10;
		System.out.println(obj.getsquare());
		System.out.println(obj.getcube());

	}

}
