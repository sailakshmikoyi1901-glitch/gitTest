package nov8_25javatest;

public class ProductPrices {
	double a,b,c;
	public double getTotal() {
		return a+b+c;
	}
    public double getAvg() {
    	return (a+b+c)/2;
    }
	public static void main(String[] args) {
		ProductPrices obj=new ProductPrices();
		obj.a=100.50;
		obj.b=125.40;
		obj.c=150.10;
		System.out.println(obj.getTotal());
		System.out.println(obj.getAvg());

	}

}
