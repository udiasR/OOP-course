package p2;

public class Pawn extends Piece{
	private char el = 'P';
	
	
	Pawn(Color x, Position pos){
		super(x, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
	    int dx = b.getI() - this.pos.getI();
	    int dy = b.getJ() - this.pos.getJ();

	    if (this.color == Color.WHITE) {
	        if (dy == 0 && dx == -1) return true;
	        if (dy == 0 && dx == -2 && this.pos.getI() == 7) return true; 
	    }

	    if (this.color == Color.BLACK) {
	        if (dy == 0 && dx == 1) return true;
	        if (dy == 0 && dx == 2 && this.pos.getI() == 2) return true;  
	    }

	    return false;
	}


	public char getEl() {
		return el;
	}
}

