package p5;
import practice2.Time;

import java.util.Calendar;
import java.util.GregorianCalendar;

import p4.Employee;

public class Main {
    public static void main(String[] args) {
        Chocolate[] chocolates = {
            new Chocolate("Twix", 50),
            new Chocolate("Mars", 45),
            new Chocolate("Bounty", 55)
        };

        System.out.println("Before sorting:");
        for (Chocolate c : chocolates) System.out.println(c);

        Sort.bubbleSort(chocolates);

        System.out.println("\nAfter Bubble Sort:");
        for (Chocolate c : chocolates) System.out.println(c);

        Time[] times = {
            new Time(12, 30, 23),
            new Time(9, 45, 23),
            new Time(15, 0, 23)
        };
        
        Employee[] sdf = {
                new Employee("Twix", 50.00, new GregorianCalendar(2018, Calendar.JULY, 20).getTime(), "dfsdfs"),
                new Employee("Twix", 50.00, new GregorianCalendar(2018, Calendar.JULY, 20).getTime(), "dfsdfs"),
                new Employee("Twix", 50.00, new GregorianCalendar(2018, Calendar.JULY, 20).getTime(), "dfsdfs"),
                
        };

        System.out.println("\nBefore sorting times:");
        for (Time t : times) System.out.println(t);

        Sort.mergeSort(sdf);

        System.out.println("\nAfter Merge Sort:");
        for (Time t : times) System.out.println(t);
    }
}