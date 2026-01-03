package constructor;

public class Book {
	private int bookId;
	private String title;
	private int availableCopies;
	
	public Book(int bookId, String title, int availableCopies) {
		this.bookId=bookId;
		this.title="title";
		this.availableCopies=availableCopies;
	}
	
	public int getBookId(int bookid) {
		return bookId;
	}
	public String getTitle(String Title) {
		return title;
	}
	public int getavailablecopies(int availablecopies) {
		return availableCopies;
	}
	public void borrowBook() {
		if(availableCopies!=0) {
			availableCopies--;
			System.out.println("Book borrowed successfully! Updated Available Copies:"+ availableCopies);
		} else {
			System.out.println("Book is not available for borrowing");
		}
	}
	public void returnBook() {
		   availableCopies++;
			System.out.println("Book returned successfully! Updated Available Copies:"+ availableCopies);			
	}
}
