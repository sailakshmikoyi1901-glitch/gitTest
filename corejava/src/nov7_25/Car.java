package nov7_25;

public class Car {
	int carId;
	String brand;
	String model;
	double rentalPricePerDay;
	public int getcarid() {
		return carId;
	}
	public String getbrand() {
		return brand;
	}
	public String getmodel() {
		return model;
	}
	public double getrentalprice() {
		return rentalPricePerDay;
	}
	public void setId(int carid) {
		carId=carid;
	}
	public void setBrand(String brand1) {
		brand=brand1;
	}
	public void setModel(String model1) {
		model=model1;
	}
	public void setrentalPrice(double rentalpriceperday) {
		rentalPricePerDay=rentalpriceperday;
	}
}
