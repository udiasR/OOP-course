package lab1;

public class Temperature {
	enum Type{
		F, C;
	}
	
	
	private double value;
	private Type type;
	
	
	Temperature(Type x){
		this.type = x;
		this.value = 0;
	}
	
	
	Temperature(double x){
		this.type = Type.C;
		this.value = x;
	}
	
	Temperature(double x, Type y){
		this.type = y;
		this.value = x;
	}
	
	Temperature(){
		this.type = Type.C;
		this.value = 0;
	}
	
	// 1
	
	public double returnCels() {
		if(this.type == Type.C)  return this.value;
		else return 5*(this.value - 32)/9;
	}
	
	public double returnFahr() {
		if(this.type == Type.F) {
			return this.value;
		}else {
			return 9*(this.value / 5) + 32;
		}
	}
	
	
	//2
	
	public void setValue(int x) {
		this.value = x;
	}
	
	public void setType(Type x) {
		this.type = x;
	}
	public void setBoth(Type x, int y) {
		this.value = y;
		this.type = x;
	}
	
	
	
	//3
	public Type scale() {
		return this.type;
	}
	
	
	
	
	public static void main(String[] args) {
		Temperature first = new Temperature(15);
		
		System.out.println(first.returnFahr());
		
		
	}
}
