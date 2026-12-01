import java.util.Scanner;

public class ProperFactorSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            int sum = 0;

            for (int i = 1; i <= number / 2; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }

            System.out.println("Sum of factors excluding the number itself: " + sum);
        }

        scanner.close();
    }
}
