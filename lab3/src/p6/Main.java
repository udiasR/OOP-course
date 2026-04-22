package p6;

public class Main {
    public static void main(String[] args) {

        Person john = new Employee("John", 30, "Engineer");
        Person alice = new PhDStudent("Alice", 26, "CS", "AI");

        Animal cat = new Cat("Murka", 5);
        Animal dog = new Dog("Rex", 3);

        john.assignPet(cat);
        alice.assignPet(dog); // should be rejected

        PersonRegistry registry = new PersonRegistry();
        registry.addPerson(john);
        registry.addPerson(alice);

        System.out.println("=== Initial ===");
        registry.printAll();

        System.out.println("\n=== Vacation ===");
        john.leavePetWith(alice);

        registry.printAll();

        System.out.println("\n=== Return ===");
        john.retrievePetFrom(alice);

        registry.printAll();
    }
}
