package lab1;

import java.util.ArrayList;

class Course{
	private String name;
	private String description;
	private int credits;
	private ArrayList<String> prerequisites;
	
	Course(String name, String desc, int x, ArrayList<String> prereq){
		this.name = name;
		this.description = desc;
		this.credits = x;
		this.prerequisites = prereq;
	}
	
	
	public String getName() {
		return this.name;
	}
	
	public String getDesc() {
		return this.description;
	}
	
	public int getCredits() {
		return this.credits;
	}
	
	public ArrayList<String> getPrereq(){
		return this.prerequisites;
	}
	
}