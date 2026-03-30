package employee.tab;

public abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Abstract method (must be implemented by child classes)
    public abstract double calculateSalary();

    public String getName() {
        return name;
    }
}