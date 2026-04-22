package lab1;
import practice2.Student;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;




// only one public class inside one file(which one will be ran);

public class GradeBookTest {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        Course oop = new Course(
                "CS101 Object-oriented Programming and Design",
                "OOP course",
                5,
                new ArrayList<>()
        );

        GradeBook x = new GradeBook(oop);

        x.displayMessage();
        
        System.out.println("\n Please, input grades for students\n");
        int n = sc.nextInt();
        
        for(int i = 0; i < n;i++) {
        	System.out.println("Student ");
        	String name = sc.next();
        	int mark = sc.nextInt();
        	
        	Student Dias = new Student(name);
        	x.addGrade(Dias, mark);
        	
        }
        
        sc.close();
        
        x.displayGradeReport();
        x.GradesDistribution();
        
        
    }
	
	
	
	
}
