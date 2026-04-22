package p5;

public abstract class Person {
	private String name;
	private int age;
	private Animal pet;
	private boolean has = false;
	
	Person(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	
	
	
	public void assignPet(Animal pet) {
		this.pet = pet;
		this.has = true;
	}
	
	public void removePet() {
		this.pet = null;
		has = false;
	}
	
	public boolean hasPet() {
		return this.has;
	}
	
	public abstract String getOccupation();
	
	public String toString() {
	    return "Name: " + name + ", Age: " + age + ", Has pet: " + has +
	    		(this.has ? ",\nPet: " + this.pet.toString() : "");
	}
	
	@Override
	public boolean equals(Object o) {
		if(o == this)return true;
		if(!(o instanceof Person)) return false;
		
		Person p = (Person)o;
		
		return p.name.equals(this.name) && 
				p.age == this.age && 
				p.has == this.has && 
				p.pet.equals(this.pet);
	}
	
	
	@Override
	public int hashCode() {
		int res =17;
		res = 31 * res + this.name.hashCode();
		res = 31 * res + this.age;
		
		return res;
		
		
	}




	public void leavePetWith(Person alice) {
		// TODO Auto-generated method stub
		if(this.has && !alice.has) {
			if((alice instanceof PhDStudent) && this.pet instanceof Dog) {
				System.out.println("Please, try again!!! \nIt is not possible to assign a pet to PhDStudent ");
				return;
			}
			
			alice.assignPet(this.pet);
			this.removePet();
		}else {
			System.out.println("It is not possible !!! ");
		}
		
	}




	public void retrievePetFrom(Person alice) {
		this.assignPet(alice.pet);
		alice.removePet();
		
		// TODO Auto-generated method stub
		
	}
	
	
	
}
