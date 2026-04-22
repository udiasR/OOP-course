package p5.lab3;

import p5.Animal;

public interface PetOwner {
    void assignPet(Animal pet);
    void removePet();
    boolean hasPet();
}