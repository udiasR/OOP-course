package p1B;

public class Main {

	public static void main(String[] args) {
		LibraryItem first = new Book("Исповедь. О жизни", "Лев Толстой", 1882, 288);
		
//		LibraryItem x = new LibraryItem("Исповедь. О жизни", "Лев Толстой", 1882);   abstract
		
		System.out.println(first.toString());
	}

}
