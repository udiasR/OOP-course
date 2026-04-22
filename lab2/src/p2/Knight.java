package p2;

public class Knight extends Piece{
	private char el = 'H';
	
	Knight(Color x, Position pos){
		super(x, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
		int x = Math.abs(b.getI() - this.pos.getI());
		int y = Math.abs(b.getJ() - this.pos.getJ());
		
		
		if(x == 2 && y == 1 && b.getI() <= 8 && b.getI() >= 1 && y >= 1 && y <= 8)
			return true;
		else if(x == 1 && y == 2 && b.getI() <= 8 && b.getI() >= 1 && y >= 1 && y <= 8)
			return true;
		else return false;
	}


	public char getEl() {
		return el;
	}
 
}
