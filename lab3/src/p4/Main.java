package p4;

import java.util.*;

//Test class for Employee and Manager
public class Main {
// @SuppressWarnings("unchecked")
public static void main(String[] args) throws CloneNotSupportedException {

     // Create some Employees
     Employee e1 = new Employee("Alice", 50000, new GregorianCalendar(2020, Calendar.JANUARY, 15).getTime(), "NI12345");
     Employee e2 = new Employee("Bob", 60000, new GregorianCalendar(2019, Calendar.MARCH, 10).getTime(), "NI67890");
     Employee e3 = new Employee("Charlie", 50000, new GregorianCalendar(2021, Calendar.JUNE, 5).getTime(), "NI54321");

     // Create a Manager
     Manager m1 = new Manager("David", 80000, new GregorianCalendar(2018, Calendar.JULY, 20).getTime(), "NI11111", 10000);
     Manager m2 = new Manager("Eve", 80000, new GregorianCalendar(2018, Calendar.JULY, 20).getTime(), "NI22222", 15000);

     // Add employees to manager's team
     m1.Employees.add(e1);
     m1.Employees.add(e2);

     m2.Employees.add(e3);

     // Display Employees
     System.out.println("Employees:");
     System.out.println(e1);
     System.out.println(e2);
     System.out.println(e3);

     // Display Managers
     System.out.println("\nManagers:");
     System.out.println(m1);
     System.out.println(m2);

     // Test equals
     System.out.println("\nTesting equals:");
     System.out.println("e1 equals e3? " + e1.equals(e3));
     System.out.println("m1 equals m2? " + m1.equals(m2));

     // Test compareTo
     List<Employee> allEmployees = new ArrayList<>();
     allEmployees.add(e1);
     allEmployees.add(e2);
     allEmployees.add(e3);

     Collections.sort(allEmployees); // Sort by salary (and bonus for managers)
     System.out.println("\nEmployees sorted by salary/bonus:");
     for (Employee e : allEmployees) {
         System.out.println(e);
     }

     // Test NameComparator
     allEmployees.sort(new NameComparator());
     System.out.println("\nEmployees sorted by name:");
     for (Employee e : allEmployees) {
         System.out.println(e);
     }

     // Test HireDateComparator
     allEmployees.sort(new HireDateComparator());
     System.out.println("\nEmployees sorted by hire date:");
     for (Employee e : allEmployees) {
         System.out.println(e);
     }

     // Test clone
     Employee e1Clone = (Employee) e1.clone();
     System.out.println("\nCloned Employee:");
     System.out.println(e1Clone);
     System.out.println("e1 == e1Clone? " + (e1 == e1Clone));
     System.out.println("e1.equals(e1Clone)? " + e1.equals(e1Clone));
 }
}
