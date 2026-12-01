//Calculate employee gross salary
//Formula: Gross Salary = Basic Salary + HRA + DA


import java.util.Scanner;
public class CalculateSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter basic salary:");
        double basicSalary = sc.nextDouble();

        System.out.println("Enter HRA:");
        double hra = sc.nextDouble();

        System.out.println("Enter DA:");
        double da = sc.nextDouble();

        double grossSalary = basicSalary + hra + da;
        System.out.println("Gross Salary: " + grossSalary);
    }
}
