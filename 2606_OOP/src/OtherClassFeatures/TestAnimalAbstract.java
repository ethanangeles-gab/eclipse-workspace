package OtherClassFeatures;

import Polymorphism.Animal;
import Polymorphism.Bird;
import Polymorphism.Mammal;

//TestAnimal.java
    public class TestAnimalAbstract {
        public static void main(String args[]) {
            Mammal dog = new Mammal();
            Bird eagle = new Bird();
            System.out.println("Passing a Mammal (dog): ");
            doAnimalStuff(dog);
            System.out.println("\nPassing a Bird (eagle): ");
            doAnimalStuff(eagle);
        }

        public static void doAnimalStuff(Animal a) {
            a.eat();
            a.breath();
            a.sleep();
            a.play();
            if (a instanceof Mammal) {
                Mammal m = (Mammal) a;
                m.feedYoung();
            } else if (a instanceof Bird) {
                Bird b = (Bird) a;
                b.layEggs();
                b.buildNest();
            }
        }
    }
