package p2;

public class Position {
	
	private int i;
	private int j;
	
	Position(int i, int j){
		this.i = i;
		this.j = j;
	}
	
	public void setPos(int i, int j) {
		this.i = i;
		this.j = j;
	}
	
	
	public String getPos() {
		return this.i + " " + this.j;
	}
	
	public int getI() {
		return this.i;
	}
	
	public int getJ() {
		return this.i;
	}
	
}
