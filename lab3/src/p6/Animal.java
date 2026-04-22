package p6;

import java.io.Serializable;

public abstract class Animal implements SoundMaker, Serializable {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public String getSound() {
    	return "some default voice";
    }
    
    @Override
    public String toString() {
        return name + " (" + age + "): " + getSound();
    }
}
