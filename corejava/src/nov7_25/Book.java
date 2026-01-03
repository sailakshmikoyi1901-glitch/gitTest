package nov7_25;

public class Book {
	int bookId;
	String title;
	String author;
	double price;
	public int getbookid() {
		return bookId;
	}
	public String gettitel() {
		return title;
	}
	public String getauthor() {
		return author;
	}
	public double getprice() {
		return price;
	}
	public void setId(int bookid) {
		bookId=bookid;
	}
	public void setTitle(String title1) {
		title=title1;
	}
	public void setAuthor(String author1) {
		author=author1;
	}
	public void setPrice(double price1) {
		price=price1;
	}

}
