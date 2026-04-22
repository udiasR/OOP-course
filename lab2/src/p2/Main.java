package p2;
import java.util.Scanner;

public class Main {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Game is Started!!!");
		
		Board game = new Board();
		game.toGame();
		
		King whiteKing = (King)game.getAPiece(1, 5);
		King blackKing = (King)game.getAPiece(8, 5);
		
		
		
		
//		while(!game.CheckMate(whiteKing) && !game.CheckMate(blackKing)) {
			System.out.print("White(char a, int b):");
			
			char a = sc.next().charAt(0);
			int b = sc.nextInt();
			
			char as = sc.next().charAt(0);
			int bs = sc.nextInt();
			
			Position start = new Position(b, a-'a'+1);
			Position end = new Position(bs, as-'a'+1);
			
			game.move(start, end);
			
			
			System.out.print("Black(char a, int b):");
			
			a = sc.next().charAt(0);
			b = sc.nextInt();
			
			as = sc.next().charAt(0);
			bs = sc.nextInt();
			
			start = new Position(b, a-'a'+1);
			end = new Position(bs, as-'a'+1);
			
			game.move(start, end);
			
		
		
		
		
		sc.close();

	}

}
