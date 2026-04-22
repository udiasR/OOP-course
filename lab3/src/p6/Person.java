package p6;

import java.io.Serializable;

public abstract class Person implements PetOwner, Comparable<Person>, Serializable {
    protected String name;
    protected int age;
    protected Animal pet;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void assignPet(Animal pet) {
        this.pet = pet;
    }

    public void removePet() {
        this.pet = null;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void leavePetWith(Person other) {
        if (!hasPet()) {
            System.out.println(name + " has no pet!");
            return;
        }
        other.assignPet(pet);
        this.removePet();
    }

    public void retrievePetFrom(Person other) {
        if (!other.hasPet()) {
            System.out.println(other.name + " has no pet!");
            return;
        }
        this.assignPet(other.pet);
        other.removePet();
    }

    @Override
    public int compareTo(Person o) {
        return this.age - o.age;
    }

    public abstract String getOccupation();

    @Override
    public String toString() {
        return name + " (" + age + ") - " + getOccupation() +
                (hasPet() ? " | Pet: " + pet : " | No Pet");
    }
}
