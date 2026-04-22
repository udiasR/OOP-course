package lab1;
import java.util.ArrayList;



public class DragonLaunch {
	// vector of people;
	ArrayList<Person> vector = new ArrayList<Person>();
	
	public void kidnap(Person p) {
		if(!vector.isEmpty() && vector.get(vector.size()-1).getG() == Gender.B && p.getG() == Gender.G) {
			vector.remove(vector.size()-1);
		}else {
			vector.add(p);
		}
	}
	
	
	public boolean willDragonEatOrNot() {
		if(vector.size() > 0)return true;
		
		return false;
	}
	
	public static void main(String[]  args) {
		DragonLaunch X = new DragonLaunch();
		Person first = new Person(Gender.B , "Dias");
		Person second = new Person(Gender.B , "Potter");
		Person third = new Person(Gender.G , "Akmaral");
		Person fourth = new Person(Gender.G , "Diana");
		
		X.kidnap(first);
		X.kidnap(second);
		X.kidnap(third);
		X.kidnap(fourth);
		
		System.out.println(X.willDragonEatOrNot());
	}

}



