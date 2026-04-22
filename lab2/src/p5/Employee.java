package p5;

public class Employee extends Person{
	private String type;
	private double salary;
	
	Employee(String name, int age, String type){
		super(name, age);
		this.setType(type);
	}

	public void levelUp() {
		this.salary*=1.50;
	}

	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String getOccupation() {
		return "Employee";
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
