import java.util.Scanner;

public class AmicableNumbers {
    public static int sumOfProperFactors(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int first = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int second = scanner.nextInt();

        if (first > 0 && second > 0
                && sumOfProperFactors(first) == second
                && sumOfProperFactors(second) == first) {
            System.out.println(first + " and " + second + " are amicable numbers.");
        } else {
            System.out.println(first + " and " + second + " are not amicable numbers.");
        }

        scanner.close();
    }
}
