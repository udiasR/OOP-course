package p5;

public class PhDStudent extends Person {
	private boolean isResearching = false;
	private String major;
	private String area;

	PhDStudent(String name, int age, String major, String area) {
		super(name, age);
		this.setMajor(major);
		this.setArea(area);
		this.isResearching = true;
	}

	@Override
	public void assignPet(Animal pet) {
		if(pet instanceof Dog) {
			System.out.println("You cannot assign a dog to PhDStudent");
		}else {
			super.assignPet(pet);
		}
	}
	
	
	
	@Override
	public String getOccupation() {
		return "PhDStudent";
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public boolean isResearching() {
		return isResearching;
	}

	public void setResearching(boolean isResearching) {
		this.isResearching = isResearching;
	}
}
