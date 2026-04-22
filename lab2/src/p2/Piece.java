package p2;

public abstract class Piece {
	protected Position pos;
	protected Color color;
	private char el;
	
	Piece(Color color, Position pos){
		this.pos = pos;
		this.color = color;
	}


	public abstract boolean isLegalMove(Position b);


	public char getEl() {
		return el;
	}
	
	public void setPosition(char a, int b) {
		this.pos.setPos(a, b);
	}
	
}