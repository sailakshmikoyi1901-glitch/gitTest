package nov4_25;

public class Book {
	String bookTitle;
	String author;
	long  isbn;
	public void addBookDetails(String bookTitle1, String author1, long isbn1) {
		bookTitle=bookTitle1;
		author=author1;
		isbn=isbn1; 
	}
	public String displayDetails() {
		return bookTitle+" "+author+" "+isbn;
	}

	public static void main(String[] args) {
		Book obj=new Book();
		obj.bookTitle="java";
		obj.author="sai";
		obj.isbn=10;
		System.out.println(obj.displayDetails());
		

	}

}
