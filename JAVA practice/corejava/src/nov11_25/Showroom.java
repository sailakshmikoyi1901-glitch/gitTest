package nov11_25;

public class Showroom {
	public void displayCar(Car c) {
		System.out.println("Car Brand:"+c.carbrand);
		System.out.println("Car Price:"+c.carprice);
	
	}

	public static void main(String[] args) {
		Showroom obj1=new Showroom();
		Car obj=new Car();
		obj.carbrand="Tesla";
		obj.carprice=75000.5;
		obj1.displayCar(obj);
	

	}

}
