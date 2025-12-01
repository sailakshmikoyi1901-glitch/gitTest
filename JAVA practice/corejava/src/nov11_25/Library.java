package nov11_25;

public class Library {
	public void addBook(Book b) {
		System.out.println("Book added:"+b.title+"The Complete Reference by "+b.author);
		
	}

	public static void main(String[] args) {
		Library obj2=new Library();
		Book obj1=new Book();
		obj1.title="Java:";
		obj1.author="Herbert Schildt";
		obj2.addBook(obj1);

	}

}
