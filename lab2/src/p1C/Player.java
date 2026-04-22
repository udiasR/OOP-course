package p1C;

import java.util.Objects;

public class Player {
	private String firstName;
	private String lastName;
	private String country;
	private int assist;
	private int goals;
	
	{
		this.goals = 0;
		this.assist = 0;
	}
	
	Player(String firstName, String lastName, String country){
		this.setFirstName(firstName);
		this.setLastName(lastName);
		this.setCountry(country);
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getAssist() {
		return assist;
	}

	public void setAssist(int assist) {
		this.assist = assist;
	}

	public int getGoals() {
		return goals;
	}

	public void setGoals(int goals) {
		this.goals = goals;
	}
	
	public void goaaal() {
		goals+=1;
	}

	public void whatAPass (){
		this.assist+=1;
	}
	
	public boolean equals(Object o) {
		if(o == this) return true;
		
		if(!(o instanceof Player))return false;
		
		Player x = (Player) o;
		
		return Objects.equals(x.firstName, this.firstName) &&
				Objects.equals(x.lastName, this.lastName) &&
				Objects.equals(x.country, this.country) &&
				Objects.equals(x.goals, this.goals) &&
				Objects.equals(x.assist, this.assist);

	}
	
	
	public int hashCode() {
	    return Objects.hash(firstName, lastName, country, goals, assist);
	}
	
	public String toString() {
	    return "Player{" +
	            "FirstName='" + firstName + '\'' +
	            ", LastName='" + lastName + '\'' +
	            ", Country='" + country + '\'' +
	            ", Goals=" + goals +
	            ", Assist=" + assist;
	}
}