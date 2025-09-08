package ShiningInheritance;

class Director extends Manager {

    public double carAllowance = 50000.00;

    public Director(String name, double salary, String department) {
        super(name, salary, department);
    }

    public Director() {

    }

    public String getDetails() {
        return super.getDetails() + "\n" +
                "Car allowance: " + carAllowance;
    }

    public void playGolf() {
        System.out.println("Playing golf...");
    }
}

