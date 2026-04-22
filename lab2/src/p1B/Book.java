package p1B;

public class Book extends LibraryItem {
	private int numberOfPages;
	
	public Book(String title, String author, int year, int pages) {
		super(title, author, year);
		this.numberOfPages = pages;
	}
	
	
	int timeToComplete() {
		return this.numberOfPages * 3;
	}
	
	public String toString() {
		return super.getTitle() + ' ' + "by " + super.getAuthor() + ' ' + super.getYear() + ' ' + this.numberOfPages + "pages";
	}
	

}
