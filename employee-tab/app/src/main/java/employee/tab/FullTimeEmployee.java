package employee.tab;

public class FullTimeEmployee extends Employee {
    private final double transportAllowance;

    public FullTimeEmployee(String name, double baseSalary, double transportAllowance) {
        super(name, baseSalary);
        this.transportAllowance = transportAllowance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + transportAllowance;
    }
}
