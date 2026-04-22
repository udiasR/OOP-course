package p5;
import java.util.Vector;

public class PersonRegistry {
	Vector<Person> v = new Vector<Person>();
	
	public void addPerson(Person p) {
		v.add(p);
	}
	
	public void removePersonIdx(int idx) {
		v.remove(idx);
	}
	
	public void removePerson(Person p) {
		for(int i = 0; i < v.size();i++) {
			if(v.get(i) == p) {
				v.remove(i);
				return;
			}
		}
	}
	
	public Vector<Person> peopleWithPets(){
		Vector<Person> res = new Vector<Person>();
		
		for(int i = 0; i < v.size();i++) {
			if(v.get(i).hasPet()) {
				res.add(v.get(i));
			}
		}
		
		return res;
	}
	
	public Vector<Person> peopleWithoutPets(){
		Vector<Person> res = new Vector<Person>();
		
		for(int i = 0; i < v.size();i++) {
			if(!v.get(i).hasPet()) {
				res.add(v.get(i));
			}
		}
		
		return res;
	}
	
	public void toStringInfo() {
		for(int i = 0; i < v.size();i++) {
			System.out.println(v.get(i).toString() + " has a ");
		}
	}
	
	
	
	
	
	
}
