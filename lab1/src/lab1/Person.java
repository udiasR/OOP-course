package lab1;

enum Gender{
	B, G;
}


class Person{
	private Gender g;
	private String name;
	
	Person(Gender g, String name){
		this.g = g;
		this.name = name;
	}
	
	
	public Gender getG() {
		return this.g;
	}
	
	
	public String getName() {
		return this.name;
	}
	
	
	public String toString() {
		return this.name;
	}
	
}
