package p5;

public class Cat extends Animal{
	Cat(String name, int age){
		super(name, age);
	}

	@Override
	public String getSound() {
		// TODO Auto-generated method stub
		return "Meow";
	}

}
