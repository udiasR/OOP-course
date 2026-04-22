package pracitce4;

public class Cat extends Animal implements CanHavePizza{

	Cat(String name, String gender) {
		super(name, gender);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void eatPizza() {
		// TODO Auto-generated method stub
		System.out.println(name + " (cat) is eating pizza 😺");
		
	}

}
