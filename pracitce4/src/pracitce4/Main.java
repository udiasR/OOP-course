package pracitce4;

public class Main {
    public static void main(String[] args) {

        // Create objects
        Student s = new Student("Dias");
        Cat c = new Cat("Barsik", "female");

        // Direct calls
        s.eatPizza();
        s.retakeExam();
        s.move();
        s.dance();

        System.out.println("-----");

        c.eatPizza();

        System.out.println("-----");

        // Polymorphism examples
        CanHavePizza p1 = s;
        CanHavePizza p2 = c;

        p1.eatPizza();
        p2.eatPizza();

        System.out.println("-----");

        Movable m = s;
        m.move();

        System.out.println("-----");

        CanHaveParty party = s;
        party.move();
        party.dance();
    }
}