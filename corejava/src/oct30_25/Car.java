package oct30_25;

public class Car {
	static String showRoomName="Elite Motors";
	String modelName;
	int price;
	public void displayDetails() {
		System.out.println("showRoomillame!"+showRoomName);
		System.out.println("Car Model:"+modelName);
		System.out.println("Car Price:"+price);
	}
	public static void main(String[] args) {
		Car obj=new Car();
		Car obj2=new Car();
		obj.modelName="Tesla Model S";
		obj.price=80000;
		obj2.modelName="BMW X5";
		obj.price=75000;
		obj.displayDetails();
		System.out.println("----------");
		obj2.displayDetails();
	}
}
