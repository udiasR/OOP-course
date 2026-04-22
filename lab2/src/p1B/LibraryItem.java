package p1B;

public abstract class LibraryItem {
	private String title;
	private String author;
	private int publicationYear;
	
	LibraryItem(String title, String author, int year){
		this.title = title;
		this.author = author;
		this.publicationYear = year;
	}
	
	
	public String getTitle() {
		return this.title;
	}
	
	public String getAuthor() {
		return this.author;
	}
	
	public int getYear() {
		return this.publicationYear;
	}
	
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setYear(int year) {
		this.publicationYear = year;
	}
	
	
	abstract int timeToComplete();
	
	
	public String toString() {
		return this.title + ' ' + "by " + this.author + ' ' + this.publicationYear;
	}
	
}
