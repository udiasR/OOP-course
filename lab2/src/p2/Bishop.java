package p2;

public class Bishop extends Piece{
	private char el = 'B';
	
	Bishop(Color color, Position pos){
		super(color, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
		int x = Math.abs(b.getI() - this.pos.getI());
		int y = Math.abs(b.getJ() - this.pos.getJ());
		
		if(x == y && b.getI() <= 8 && b.getI() >= 1 && b.getJ() >= 1 && b.getJ() <= 8)
			return true;
		else return false;
		
	}


	public char getEl() {
		return el;
	}

}


//b.getX()-'a'+1 <= 8 && b.getX()-'a'+1 >= 1
