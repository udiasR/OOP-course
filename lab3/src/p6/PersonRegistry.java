package p6;

import java.util.ArrayList;
import java.util.List;

public class PersonRegistry {
    private List<Person> people = new ArrayList<>();

    public void addPerson(Person p) {
        people.add(p);
    }

    public void removePerson(Person p) {
        people.remove(p);
    }

    public void printAll() {
        for (Person p : people) {
            System.out.println(p);
        }
    }

    public void printWithPets() {
        for (Person p : people) {
            if (p.hasPet()) {
                System.out.println(p);
            }
        }
    }
}