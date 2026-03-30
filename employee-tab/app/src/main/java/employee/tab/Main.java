package employee.tab;

public class Main {
    public static void main(String[] args) {

        Employee fullTime = new FullTimeEmployee("Akemi", 5000000, 1000000);
        Employee partTime = new PartTimeEmployee("Rin", 80, 50000);

        System.out.println("Full Time Employee:");
        System.out.println("Name: " + fullTime.getName());
        System.out.println("Salary: " + fullTime.calculateSalary());

        System.out.println("\nPart Time Employee:");
        System.out.println("Name: " + partTime.getName());
        System.out.println("Salary: " + partTime.calculateSalary());
    }
}
