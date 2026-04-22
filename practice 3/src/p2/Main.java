package p2;
import java.util.HashSet;

public class Main {

	public static void main(String[] args) {
		HashSet<Person> s = new HashSet<Person>();
		
		Person first = new Person("Dias", "abay 92");
		Person second = new Student("Abay", "galieva 93", "IT", 2026, 54.67);
		Staff third = new Staff("Gali", "fg43", "Bilim Inn", 45);
		
		s.add(first);
		s.add(second);
		s.add(third);
		
		
		for(Person x : s) {
			System.out.println(x.toString());
		}
		

	}

}
