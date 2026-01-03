package nov7_25;

public class Library {

	public static void main(String[] args) {
		Book obj=new Book();
		obj.setId(12345);
		obj.setTitle("java");
		obj.setAuthor("Herbert schildt");
		obj.setPrice(200.0);
		System.out.println(obj.getbookid());
		System.out.println(obj.gettitel());
		System.out.println(obj.getauthor());
		System.out.println(obj.getprice());
	}

}
