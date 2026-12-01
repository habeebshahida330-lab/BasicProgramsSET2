// Exam eligibility based on attendance
import java.util.Scanner;

class Exam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        if (attendance >= 75)
            System.out.println("Eligible for exam");
        else
            System.out.println("Not eligible for exam");
    }
}