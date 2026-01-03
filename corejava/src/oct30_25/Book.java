package oct30_25;

public class Book {
	static String libraryname="Indian library";
	String title;
	String author;
	public void displayDetails() {
		System.out.println("libraryname:"+libraryname);
		System.out.println("Book title:"+title);
		System.out.println("Book author:"+author);
	}
	public static void main(String[] args) {
		Book obj=new Book();
		Book obj2=new Book();
		obj.title="Java";
		obj.author="Jams gosling";
		obj2.title="kadali";
		obj.author="kadali";
		obj.displayDetails();
		System.out.println("----------");
		obj2.displayDetails();

	}

}
