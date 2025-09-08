package Polymorphism;

//Bird.java
public class Bird extends Animal {
// override all animal-based methods

    public void eat() {
        System.out.println("Bird Eats");
    }

    public void breath() {
        System.out.println("Bird Breath");
    }

    public void sleep() {
        System.out.println("Bird Sleeps");
    }

    // my own birdly methods
    public void layEggs() {
        System.out.println("Lay Eggs");
    }

    public void buildNest() {
        System.out.println("Build Nests");
    }
}
