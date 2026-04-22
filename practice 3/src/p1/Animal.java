package p1;

class Animal {
	private String name;
	
	Animal(String name){
		this.name = name;
	}
	
	Animal(){
		name = "no_name";
	}
	
	public String voice() {
		return "default voice";
	}
	
	public String toString() {
		return "name is " + name;
	}
	
	public void move() {
		System.out.println("Animal moves");
	}
	
}
