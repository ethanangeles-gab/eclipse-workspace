package ShiningInheritance;

class Manager extends Employee { //class signature
    public String department;

    //constructors
    public Manager(String name, double salary, String department) {
        super(name, salary, null);
        this.department = department;
    }

    public Manager(String department) {
        super();
        this.department = department;
    }

    public Manager() {

    }

    public String getDetails() {
        return super.getDetails() + "\n" +
                "Department: " + department;
    }

    public void callMeeting() {
            System.out.println("Call meeting...");
        };
    }

    /*
    public Manager testOverriding() {
        System.out.println("Override successful.");
        Manager m = new Manager();
        return m;
    } */

