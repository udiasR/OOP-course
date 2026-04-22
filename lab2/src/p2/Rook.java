package p2;

public class Rook extends Piece {
	private char el = 'R';
	
	Rook(Color color, Position pos){
		super(color, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
			
			if((b.getI() == this.pos.getI() && b.getJ() <= 8 && b.getJ() >= 1 && b.getJ() != this.pos.getJ()))
				return true;
			else if((b.getJ() == this.pos.getJ() && b.getI() <= 8 && b.getI() >= 1 && b.getI() != this.pos.getI()))
				return true;
			else return false;
	}


	public char getEl() {
		return el;
	}
}