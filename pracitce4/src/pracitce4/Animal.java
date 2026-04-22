package pracitce4;

public class Animal {
	protected String name;
	private String gender;
	
	Animal(String name, String gender){
		this.setName(name);
		this.setGender(gender);
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
