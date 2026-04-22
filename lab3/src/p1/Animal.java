package p1;

public abstract class Animal {
	private String name;
	
	Animal(String name){
		this.setName(name);
	}
	
	abstract void makeSound();

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
