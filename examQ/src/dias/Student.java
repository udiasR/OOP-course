package dias;
import java.util.Vector;

public class Student {
	private String name;
	private int studentID;
	private String grades;
	
	{
		studentID = 0;
	}
	
	Student(String name){
		this.name = name;
		this.studentID +=1;
	}
	Student(String name, String grades){
		this(name);
		this.grades = grades;
	}
	public String getName() {
		return this.name;
	}
	
	public String toString() {
		return this.name;
	}
	
	

}
