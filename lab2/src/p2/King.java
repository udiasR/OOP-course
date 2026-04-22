package p2;
public class King extends Piece{
	private char el = 'K';
	
	King(Color x, Position pos){
		super(x, pos);
	}
	
	
	@Override
	public boolean isLegalMove(Position b) {
			int x = Math.abs(b.getI() - this.pos.getI());
			int y = Math.abs(b.getJ() - this.pos.getJ());
			
			if(x >= 0 && x <= 1 && y >= 0 && y <= 1) {
				if(b.getJ() <= 8 && b.getJ() >= 1 && b.getJ() >= 1 && b.getJ() <= 8)
					return true;
				else return false;
			}
			else
				return false;
			
			
			
	}


	public char getEl() {
		return el;
	}
}





