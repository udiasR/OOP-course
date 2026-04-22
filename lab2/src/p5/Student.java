package p5;

public class Student extends Person{
	boolean isWorking = false;

	Student(String name, int age) {
		super(name, age);
	}
	
	
	
	public void gotAjob() {
		isWorking =true;
	}
	
	public void quitAjob() {
		isWorking = false;
	}
	
	@Override
	public String getOccupation() {
		return "Student";
	}

}
