package p2;

class Person {
	private String name;
	private String address;
	
	
	Person(String name, String address){
		this.name = name;
		this.address = address;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getAdress() {
		return this.address;
	}
	
	public void setAdress(String address) {
		this.address = address;
	}

	public String toString() {
		return name + ' ' + address;
	}
}
