package p1C;

import java.util.Objects;

public class Goalkeeper extends Player{
	private int cleansheets;
	private String pos;
	
	{
		setCleansheets(0);
	}

	Goalkeeper(String firstName, String lastName, String country, String pos) {
		super(firstName, lastName, country);
		this.pos = pos;
		// TODO Auto-generated constructor stub
	}

	public int getCleansheets() {
		return cleansheets;
	}

	public void setCleansheets(int cleansheets) {
		this.cleansheets = cleansheets;
	}
	
	public void setCleansheets() {
		this.cleansheets++;
	}
	
	@Override
	public boolean equals(Object o) {
		if(o == this) return true;
		
		if(!(o instanceof Player))return false;
		
		Goalkeeper x = (Goalkeeper) o;
		
		return Objects.equals(getFirstName(), x.getFirstName()) &&
	               Objects.equals(getLastName(), x.getLastName()) &&
	               Objects.equals(getCountry(), x.getCountry()) &&
	               Objects.equals(getCountry(), x.getCountry()) &&
	               Objects.equals(pos, x.pos) &&
	               Objects.equals(cleansheets, x.cleansheets);

	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(getFirstName(), getLastName(), getCountry(), getGoals(), getAssist(), pos);
	}
	
	@Override
	public String toString() {
	    return super.toString() + ", Position=" + pos + ", Clean sheets=" + this.cleansheets;
	}
	
}
