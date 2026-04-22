package p5;

public class Chocolate implements Comparable<Chocolate>{
	private double weight;
	private String name;
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	Chocolate(String name, double weight){
		this.name = name;
		this.weight = weight;
	}
	
	public String toString() {
		return "name: " + this.name + " weight is: " + this.weight;
	}
	
	public int compareTo(Chocolate x) {
		if(this.weight > x.weight)return 1;
		if(this.weight < x.weight) return -1;
		return 0;
	}

}
