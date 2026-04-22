package p1C;
import java.util.HashSet;

public class Club {

    private String clubName;
    private HashSet<Player> players;

    public Club(String clubName){
        this.clubName = clubName;
        players = new HashSet<>();
    }

    public void addPlayer(Player p){
        players.add(p);
    }

    public void showPlayers(){
        System.out.println("Club: " + clubName);

        for(Player p : players){
            System.out.println(p.toString());
        }
    }
}