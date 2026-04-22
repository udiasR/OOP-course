package lab1;
import java.util.HashMap;

public class P2 {
	
	enum Pos{
		GK,
		LB, RB, CB,
		DB, CM, AM,
		LW, ST, RW,
	}
	
	
	
	private HashMap<String, Pos> players = new HashMap<String, Pos>();
	
	final String club;
	private int numOfPlayers;
	private String captain;
	private static int numOfClubs;
	private String country;
	public static final String typeOfSport = "football";
	
	
	
	
	
	{
		this.numOfPlayers = 0;
	}
	
	
	public void add() {
		this.numOfPlayers++;
	}
	
	
	
	P2(String club, String captain, String country){
		add();
		this.club = club;
		this.country = country;
		numOfClubs++;
	}
	
	public int getNumOfClubs() {
		return numOfClubs;
	}
	
	public String GetCaptain() {
		return captain;
	}
	
	public void DoCaptain(String player) {
		this.captain = player;
	}
	
	public int numOfPlayers() {
		return this.numOfPlayers;
	}
	
	
	
	
	
	public void add(String newPlayer, Pos pos) {
		this.players.put(newPlayer, pos);
		
	}
	
	
	public static void main(String[] args) {
	    P2 barcelona = new P2("Barcelona", "Xavi", "Spain");

	    barcelona.add("Messi", Pos.RW);
	    barcelona.add("Iniesta", Pos.CM);
	    barcelona.add("Pique", Pos.CB);
	    barcelona.add("Ter Stegen", Pos.GK);

	    barcelona.DoCaptain("Pique");

	    System.out.println("Club: " + barcelona.club);
	    System.out.println("Country: " + barcelona.country);
	    System.out.println("Captain: " + barcelona.GetCaptain());
	    System.out.println("Number of players: " + barcelona.numOfPlayers());
	    System.out.println("Number of clubs created: " + barcelona.getNumOfClubs());

	    System.out.println("\nPlayers in the club:");
	    for (String player : barcelona.players.keySet()) {
	        System.out.println(player + " - " + barcelona.players.get(player));
	    }

	    P2 manchester = new P2("Manchester United", "Rashford", "England");
	    manchester.add("Bruno Fernandes", Pos.AM);
	    manchester.add("De Gea", Pos.GK);

	    System.out.println("\nNumber of clubs now: " + manchester.getNumOfClubs());
	}

	
	
	

}
