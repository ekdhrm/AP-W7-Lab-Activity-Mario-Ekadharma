package employee.tab;

public class PartTimeEmployee extends Employee {
    private final int workHours;
    private final double perHourSalary;

    public PartTimeEmployee(String name, int workHours, double perHourSalary) {
        super(name, 0); // baseSalary not used here
        this.workHours = workHours;
        this.perHourSalary = perHourSalary;
    }

    @Override
    public double calculateSalary() {
        return workHours * perHourSalary;
    }
}