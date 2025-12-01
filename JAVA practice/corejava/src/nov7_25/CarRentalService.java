package nov7_25;

public class CarRentalService {

	public static void main(String[] args) {
		Car obj=new Car();
		obj.setId(23456);
		obj.setBrand("toyota");
		obj.setModel("SUV");
		obj.setrentalPrice(3000.0);
		System.out.println(obj.getcarid());
		System.out.println(obj.getbrand());
		System.out.println(obj.getmodel());
		System.out.println(obj.getrentalprice());
	}

}
