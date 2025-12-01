package nov4_25;

public class Product {
	String productName;
	int productId;
	int  productPrice;
	public void addProductDetails(String productName1, int productId1, int  productPrice1) {
		productName=productName1;
		productId=productId1;
		productPrice=productPrice1;
	}
	public String displayDetails() {
		return productName+" "+ productId+" "+productPrice;
	}

	public static void main(String[] args) {
		Product obj=new Product();
		obj.productName="bike";
		obj.productId=2345;
		obj.productPrice=100000;
		System.out.println(obj.displayDetails());
		obj.displayDetails();

	}

}
