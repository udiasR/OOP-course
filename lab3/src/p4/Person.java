package p4;

public class Person {
	private String name;
	
	public Person(String name){
		this.name = name;
	}

	public String toString() {
		return name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public boolean equals(Object o) {
		if(o == this)return true;
		
		if(!(o instanceof Person))return false;
		
		Person p = (Person) o;
		
		
		return this.name.equals(p.getName());
	}
}
