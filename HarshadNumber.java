import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int original = number;
        int digitSum = 0;

        while (number != 0) {
            digitSum += number % 10;
            number /= 10;
        }

        if (original > 0 && digitSum != 0 && original % digitSum == 0) {
            System.out.println(original + " is a Harshad number.");
        } else {
            System.out.println(original + " is not a Harshad number.");
        }

        scanner.close();
    }
}
