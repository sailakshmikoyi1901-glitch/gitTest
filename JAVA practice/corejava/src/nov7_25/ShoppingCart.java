package nov7_25;

public class ShoppingCart {
	
	public static void main(String[] args) {
		Product obj1=new Product();
		Product obj2=new Product();
		obj1.setid(12345);
		obj1.setname("Rice");
		obj1.setprice(200);
		obj1.setquantity(2);
		System.out.println(obj1.getId()+" " +obj1.getName() +" "+ obj1.getprice() +" "+obj1.getquantity()+"kgs");
		obj2.setid(6789);
		obj2.setname("dall");
		obj2.setprice(60.0);
		obj2.setquantity(1);
		System.out.println(obj2.getId()+" "+obj2.getName()+" "+obj2.getprice()+" "+obj2.getquantity()+"kg");
		
		

	}

}
