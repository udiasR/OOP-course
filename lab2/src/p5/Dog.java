package p5;

public class Dog extends Animal{
	Dog(String name, int age){
		super(name, age);
	}

	@Override
	public String getSound() {
		// TODO Auto-generated method stub
		return "Woof";
		
	}
	
}
