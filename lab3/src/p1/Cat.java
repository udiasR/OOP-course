package p1;

public class Cat extends Animal{
	Cat(String name){
		super(name);
	}


	@Override
	void makeSound() {
		// TODO Auto-generated method stub
		System.out.println("meow");
	}
}
