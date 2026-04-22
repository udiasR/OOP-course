package p1C;

import java.util.Objects;

public class Defender extends Player{
	private String pos;

    public Defender(String firstName, String lastName, String country, int goals, String pos) {
        super(firstName, lastName, country);
        this.setPos(pos);
    }

	public String getPos() {
		return pos;
	}

	public void setPos(String pos) {
		this.pos = pos;
	}
    
	
	@Override
	public boolean equals(Object o) {
		if(o == this) return true;
		
		if(!(o instanceof Player))return false;
		
		Defender x = (Defender) o;
		
		return Objects.equals(getFirstName(), x.getFirstName()) &&
	               Objects.equals(getLastName(), x.getLastName()) &&
	               Objects.equals(getCountry(), x.getCountry()) &&
	               Objects.equals(getCountry(), x.getCountry()) &&
	               Objects.equals(pos, x.getPos());

	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(getFirstName(), getLastName(), getCountry(), getGoals(), getAssist(), pos);
	}
	
	@Override
	public String toString() {
	    return super.toString() + ", Position=" + pos;
	}
	
}
