package ShiningInheritance;

import java.time.LocalDate;

public class TestEmployee {
    public static void main(String[] args) {
       /* Employee e = new Employee();

        e.name = "Winter";
        e.salary = 10000.00;
        e.birthDate = LocalDate.of(2001,01,01);

        System.out.println(e.getDetails());
        System.out.println();

        Manager m = new Manager();
        m.name = "Karina";
        m.salary = 25000.00;
        m.birthDate = LocalDate.of(2000,04,11);
        m.department = "Rocket Puncher Dept.";

        System.out.println(m.getDetails());
        System.out.println();

        Director d = new Director();
        d.name = "Giselle";
        d.salary = 50000.00;
        d.birthDate = LocalDate.of(2000,10,30);
        d.department = "Xenoglossy Dept.";

        System.out.println(d.getDetails());
        System.out.println();

        e.testOverriding();
        m.testOverriding();

    */

        Manager m1 = new Manager("Yeri", 20000, "Red Velvet");
        System.out.println(m1.getDetails() + "\n");

        Manager m2 = new Manager("SMTOWN");
        System.out.println(m2.getDetails() + "\n");

        Employee e = new Employee("Katie Kim", LocalDate.of(1999,03,05));
        System.out.println(e.getDetails());

    }
}
