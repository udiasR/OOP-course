package pracitce4;

public class Student extends Person implements CanHavePizza, CanHaveRetake, CanHaveParty, Movable{

	Student(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void move() {
		// TODO Auto-generated method stub
		System.out.println(super.name + " is moving 🚶");
	}

	@Override
	public void dance() {
		// TODO Auto-generated method stub
		System.out.println(super.name + " is dancing 💃");
		
	}

	@Override
	public void retakeExam() {
		// TODO Auto-generated method stub
		System.out.println(super.name + " is retaking exam 📚");
	}

	@Override
	public void eatPizza() {
		// TODO Auto-generated method stub
		System.out.println(name + " is eating pizza 🍕");
		
	}

}
