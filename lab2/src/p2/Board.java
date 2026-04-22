package p2;
import java.util.Vector;

public class Board {
	private Piece[][] board;
	private Vector<Piece>white, black;
	
	
	{
		white = new Vector<>();
		black = new Vector<>();
		
		this.board = new Piece[9][9];
		board[1][1] = new Rook(Color.BLACK , new Position(1, 1));
		board[1][2] = new Knight(Color.BLACK , new Position(1, 2));
		board[1][3] = new Bishop(Color.BLACK , new Position(1, 3));
		board[1][4] = new Queen(Color.BLACK , new Position(1, 4));
		board[1][5] = new King(Color.BLACK , new Position(1, 5));
		board[1][6] = new Bishop(Color.BLACK , new Position(1, 6));
		board[1][7] = new	Knight(Color.BLACK , new Position(1, 7));
		board[1][8] = new Rook(Color.BLACK , new Position(1, 8));
		
		
		
		
		board[8][1] = new Rook(Color.WHITE , new Position(8, 1));
		board[8][2] = new Knight(Color.WHITE , new Position(8, 2));
		board[8][3] = new Bishop(Color.WHITE , new Position(8, 3));
		board[8][4] = new Queen(Color.WHITE , new Position(8, 4));
		board[8][5] = new King(Color.WHITE , new Position(8, 5));
		board[8][6] = new Bishop(Color.WHITE , new Position(8, 6));
		board[8][7] = new	Knight(Color.WHITE , new Position(8, 7));
		board[8][8] = new Rook(Color.WHITE , new Position(8, 8));
		
		for(int j = 1;j <= 8;j++) {
			board[7][j] = new Pawn(Color.WHITE , new Position(7, j));
		}
		for(int j = 1;j <= 8;j++) {
			board[2][j] = new Pawn(Color.BLACK , new Position(2, j));
		}
		
		for(int i = 7; i <= 8;i++) {
			for(int j = 1; j <= 8;j++) {
				white.add(board[i][j]);
			}
		}
		
		for(int i = 1; i <= 2;i++) {
			for(int j = 1; j <= 8;j++) {
				black.add(board[i][j]);
			}
		}
	}
	
	
	public Piece getAPiece(int i, int j) {
		return (Piece)board[i][j];
	}
	
	public boolean hasAPiece(Position p) {
		int i = p.getI();
	    int j = p.getJ();

	    
	    if(board[i][j] != null)return true;
	    return false;
	}
	
	
	public boolean pawnIsLegalMove(Position start, Position end) {
		Piece x = board[start.getI()][start.getJ()];
		
		
		if (x instanceof Pawn && x.color == Color.WHITE &&
		        start.getI() - 1 == end.getI() &&   
		        Math.abs(end.getJ() - start.getJ()) == 1 &&
		        hasAPiece(end) &&
		        board[end.getI()][end.getJ()].color == Color.BLACK)	return true;

		
		if (x instanceof Pawn && x.color == Color.BLACK &&
		        start.getI() + 1 == end.getI() &&   
		        Math.abs(end.getJ() - start.getJ()) == 1 &&
		        hasAPiece(end) &&
		        board[end.getI()][end.getJ()].color == Color.WHITE) return true;
		
		return false;
	}
	
	public void move(Position start, Position end) {
		
		if(!hasAPiece(start)) {
			System.out.println("No piece there, input again");
			return;
		}
		
		
		
		Piece x = board[start.getI()][start.getJ()];
		
		if(x instanceof Pawn && 
				x.color == Color.WHITE && 
				start.getI()+1 == end.getI() && 
				Math.abs(end.getJ()-start.getJ()) == 1 && 
				hasAPiece(end) && board[end.getI()][end.getJ()].color == Color.BLACK) {
			
			board[end.getI()][end.getJ()] = x;
			board[start.getI()][start.getJ()] = null;
			
		}else if(x instanceof Pawn && 
				x.color == Color.BLACK && 
				start.getI()-1 == end.getI() && 
				Math.abs(end.getJ()-start.getJ()) == 1 && 
				hasAPiece(end) && board[end.getI()][end.getJ()].color == Color.WHITE) {
			
			board[end.getI()][end.getJ()] = x;
			board[start.getI()][start.getJ()] = null;
			
		}
		
		
		if(!x.isLegalMove(end)) {
			System.out.println("illegal move");
	        return;
		}
		
		
		if(board[end.getI()][end.getJ()] != null && board[end.getI()][end.getJ()].color == x.color) {
			System.out.println("It is not possible to eat yourself");
			return;
		}
		
		board[end.getI()][end.getJ()] = x;
		board[start.getI()][start.getJ()] = null;
		
	}
	
	
	
	
	
	public boolean Check(Position kingAim) {

		
		for(int k = 0; k < white.size();k++) {
			if(white.get(k).isLegalMove(kingAim)){
				return true;
			}
		}
		
		
		for(int k = 0; k < black.size();k++) {
			if(black.get(k).isLegalMove(kingAim)){
				return true;
			}
		}
		
		
		
		return false;
	}
	
	public boolean CheckMate(King x) {

	    Position king = new Position(x.pos.getI(), x.pos.getJ());

	    
	    if(!Check(king)) return false;

	    int[] xi = {-1,-1,-1,0,0,1,1,1};
	    int[] xj = {-1,0,1,-1,1,-1,0,1};

	    for(int k = 0; k < 8; k++) {

	        int pi = king.getI() + xi[k];
	        int pj = king.getJ() + xj[k];

	        if(pi >= 1 && pi <= 8 && pj >= 1 && pj <= 8) {

	            Position next = new Position(pi, pj);

	            if(x.isLegalMove(next) && !Check(next)) {
	                return false; 
	            }
	        }
	    }

	    return true; 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	public void toGame() {

	    System.out.println("    a   b   c   d   e   f   g   h");
	    System.out.println("  +---+---+---+---+---+---+---+---+");

	    for (int i = 8; i >= 1; i--) {
	        System.out.print(i + " |");  
	        for (int j = 1; j <= 8; j++) {
	            if (board[i][j] == null)
	                System.out.print("   |");
	            else
	                System.out.print(" " + board[i][j].getEl() + " |");
	        }
	        System.out.println(" " + i);
	        System.out.println("  +---+---+---+---+---+---+---+---+");
	    }

	    System.out.println("    a   b   c   d   e   f   g   h");
	}
	
	
}
