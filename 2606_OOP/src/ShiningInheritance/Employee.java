package ShiningInheritance;

import java.time.LocalDate;
class Employee {

    private String name = " ";
    private double salary;
    private LocalDate birthDate;
    private static final double BASE_SALARY = 15000.00;

    // constructors
    public Employee (String name, double salary, LocalDate birthDate) {
        this.name = name;
        this.salary = salary;
        this.birthDate = birthDate;
    }

    public Employee (String name, double salary) {
        this(name, salary, null);
    }

    public Employee (String name, LocalDate birthDate) {
        this(name, BASE_SALARY, birthDate);
    }

    public Employee () {

    }

    public String getDetails() {
        return "Name: " + name + "\n" +
                "Salary: " + salary + "\n" +
                "Date of birth: " + birthDate;
    }

    public void work() {
        System.out.println("work... work... work...");
    }

/*
    public Employee testOverriding() {
        System.out.println("Unnie naya Ningningie... return employee.");
        Employee e = new Employee();
        return e;
    } */


}
