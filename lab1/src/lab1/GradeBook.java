package lab1;

import java.util.HashMap;
import java.util.Map.Entry;

import practice2.Student;

class GradeBook {
	private Course course;
	private HashMap<Student, Integer> grades; 
	
	
	public GradeBook(Course course) {
        this.course = course;
        this.grades = new HashMap<>();
    }
	
	
	public void displayMessage() {
		System.out.print("Welcome to the grade book for " + course.getName());
	}
	
	
	public double avg() {
		int sum = 0;
		for(int i : grades.values())sum+=i;
		
		return (double)sum / grades.size();
	}
	
	public void low() {
        int mn =Integer.MAX_VALUE;
        String res = "";
        int idx = 0;
        
        for (Entry<Student, Integer> i : grades.entrySet()) {
            if (i.getValue() < mn) {
                mn = i.getValue();
               res = i.getKey().getName();
               idx = i.getKey().getID();
            }
        }

        System.out.print("Lowest grade is "+ mn + " ( Student " + res + ", id: "+ idx+").");
    }
	
	
	public void high() {
        int mx =Integer.MIN_VALUE;
        String res = "";
        int idx = 0;
        
        for (Entry<Student, Integer> i : grades.entrySet()) {
            if (i.getValue() > mx) {
                mx = i.getValue();
               res = i.getKey().getName();
               idx = i.getKey().getID();
            }
        }

        System.out.print("Highest grade is "+ mx + " ( Student " + res + ", id: "+ idx+").");
    }
	
	public void displayGradeReport() {
		System.out.print("Class average is "+ avg() + '.');
		low();
		high();
	}
	
	
	public void addGrade(Student s, int grade) {
	    grades.put(s, grade);
	}
	
	
	public void GradesDistribution() {
		System.out.println("\nGrades distribution:");

		int[] freq = new int[11];
		for(int i : grades.values()) {
			freq[i/10]++;
		}
		
		for(int i = 0; i < freq.length;i++) {
			if (i == 10)
                System.out.print("100: ");
			else if(i == 0)
				System.out.print("00" + "-" + "09" + ": ");
            else
                System.out.print((i * 10) + "-" + (i * 10 + 9) + ": ");

            for (int j = 0; j < freq[i]; j++)
                System.out.print("*");

            System.out.println();

		}
	}
	
	public String toString() {
        return "GradeBook for " + course.getName();
    }

}
