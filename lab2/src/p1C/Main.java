package p1C;

public class Main {

    public static void main(String[] args) {

        Club atletico = new Club("Atletico Madrid");

        Goalkeeper g1 = new Goalkeeper(
                "Jan",
                "Oblak",
                "Slovenia",
                "GK"
        );

        Goalkeeper g2 = new Goalkeeper(
                "Jan",
                "Oblak",
                "Slovenia",
                "GK"
        ); 
        
        Goalkeeper g3 = new Goalkeeper(
                "Marc",
                "Ter Stegen",
                "Slovenia",
                "GK"
        );
        
        if(g2.equals(g3) && g3.hashCode() == g1.hashCode()) {
        	System.out.println("YES");
        }

        atletico.addPlayer(g1);
        atletico.addPlayer(g2);

        atletico.showPlayers();
    }
}
