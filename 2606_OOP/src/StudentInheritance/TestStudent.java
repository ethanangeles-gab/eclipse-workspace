package StudentInheritance;

public class TestStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Ethan", 69420, "BSIS");
        Student s2 = new Student("Ethan", 69420, "BSIS");

        System.out.println(s1.toString());
        System.out.println(s2.toString());

        System.out.println("s1 equals s2? " + s1.equals(s2));

        System.out.println("Hashcode of s1: " + s1.hashCode());
        System.out.println("Hashcode of s2: " + s2.hashCode());

    }
}
