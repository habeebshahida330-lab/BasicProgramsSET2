import java.util.Scanner;

public class DigitDifference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = Math.abs(scanner.nextInt());

        if (number == 0) {
            System.out.println("Difference between largest and smallest digit: 0");
        } else {
            int largest = 0;
            int smallest = 9;

            while (number != 0) {
                int digit = number % 10;
                if (digit > largest) {
                    largest = digit;
                }
                if (digit < smallest) {
                    smallest = digit;
                }
                number /= 10;
            }

            System.out.println("Difference between largest and smallest digit: " + (largest - smallest));
        }

        scanner.close();
    }
}
