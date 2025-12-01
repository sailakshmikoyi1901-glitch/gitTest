package nov4_25;

public class Car {
	String  carMake;
	int carModel;
	int  manufacturingYear;
	public void addCarDetails(String carMake1, int carModel1, int manufacturingYear1) {
		carMake=carMake1;
		carModel=carModel1;
		manufacturingYear=manufacturingYear1;
	}
	public String displayDetails() {
		return carMake+" "+carModel+" "+manufacturingYear;
	}

	public static void main(String[] args) {
		Car obj=new Car();
		obj.carMake="kia";
		obj.carModel=21;
		obj.manufacturingYear=2021;
		System.out.println(obj.displayDetails());
		
		
	}

}
