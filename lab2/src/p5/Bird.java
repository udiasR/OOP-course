package p5;

public class Bird extends Animal{
	Bird(String name, int age){
		super(name, age);
	}

	@Override
	public String getSound() {
		// TODO Auto-generated method stub
		return "Chirp";
	}
}
