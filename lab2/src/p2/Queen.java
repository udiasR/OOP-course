package p2;

public class Queen extends Piece{
	private char el = 'Q';
	
	Queen(Color x, Position pos){
		super(x, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
		int x = Math.abs((b.getI()) - (this.pos.getI()));
		int y = Math.abs(b.getJ() - this.pos.getJ());
		
		if(x == y && b.getI() <= 8 && b.getI() >= 1 && b.getJ() >= 1 && b.getJ() <= 8)
			return true;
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
