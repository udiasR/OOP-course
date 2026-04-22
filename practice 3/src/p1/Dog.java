package p1;

class Dog extends Animal {
	String color;
	
	Dog(){
		super();
	}
	
	Dog(String name,String color){
		super(name);
		this.color = color;
	}
	
	public String voice() {
		return "gav-gav-gav";
	}
	
	public String toString() {
		return super.toString() + "color: " + color;
	}
	
	public void move(int distance) {
		System.out.println("Dog moves " + distance + "meters");
	}
}
