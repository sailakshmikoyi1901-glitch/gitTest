package constructor;

public class LibrarySystem {
	public static void main(String[] args) {
		Book obj=new Book(101,"Harry Potter", 2);
		System.out.println("Book Details: ");
		System.out.println("Book ID:" +obj.getBookId(101));
		System.out.println("Title:" +obj.getTitle("Harry Potter"));
		System.out.println("Available Copies:" +obj.getavailablecopies(2));
		for(int i=1; i<=5;i++) {
			if(i<=3) {
				obj.borrowBook();
			}else {
				obj.returnBook();
			}	
		}
	}
}
