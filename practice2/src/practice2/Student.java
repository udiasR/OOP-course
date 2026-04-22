package practice2;

public class Student {
	private String name;
	private int id;
	private int year;
	
	
	private static int cnt=1;
	
	public Student(String pname) {
		name = pname;
		this.id = cnt++;
	}
	
	public String getName() {
		return name;
	}
	
	public int getID() {
		return id;
	}
	
	public int incrYEAR() {
		return year+=1;
	}
	
	public static void main(String []args) {
		Student s = new Student("Dias");
		s.incrYEAR();
		System.out.println(s.year);
		System.out.println(s.name);
		s.name="dfghj";
		System.out.println(s.name);
	}

}
