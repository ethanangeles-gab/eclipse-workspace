package ShiningInheritance;

public class HomogenousArray {
    public static void main(String[] args) {
        // Declare an array of Employee objects with size 10
        Employee[] staff = new Employee[10];

        // Assign individual Employee, Manager, and Director objects to the array elements
        staff[0] = new Employee();
        staff[1] = new Manager();
        staff[2] = new Director();

        // Correct loop syntax
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]); // Print the object at each index
        }

        // Implement the doStuff method to handle different object types
        doStuff(staff[0]);
        doStuff(staff[1]);
        doStuff(staff[2]);
    }

    // Implement the doStuff method to check object types and perform actions
    public static void doStuff(Employee e) {
        e.work();
        if (e instanceof Director) {
            System.out.println("Director");
        }

        if (e instanceof Manager) {
            System.out.println("Manager");
        }

        System.out.println("Employee");
    }
}

