package staticmethods;

public class CircleAreaandPerimeter {
	static int r=5;
	public static void Area() {
		double area=3.14*r*r;
		System.out.println(area);
	}
	public static void Perimeter() {
		double p=2*3.14*r;
		System.out.println(p);
	}

	public static void main(String[] args) {
		Area();
		Perimeter();
		
	}

}
