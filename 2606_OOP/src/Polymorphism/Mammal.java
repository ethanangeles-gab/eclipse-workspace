package Polymorphism;

// Mammal.java

public class Mammal extends Animal {

// override all animal-based methods

    public void eat() {
        System.out.println("Mammal Eats");
    }

    public void breath() {
        System.out.println("Mammal Breath");
    }

    public void sleep() {
        System.out.println("Mammal Sleeps");

    }

    // my own mammalic methods
    public void feedYoung() {
        System.out.println("Feed Young");

    }

}
