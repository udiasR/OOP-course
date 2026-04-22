package p5;

public abstract class Animal {
	private String name;
	private int age;
	
	Animal(String name, int age){
		this.setName(name);
		this.setAge(age);
	}
	
	public abstract String getSound();

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	public String toString() {
		return " name: "+this.name + ", age: " + this.age;
	}
	

}
