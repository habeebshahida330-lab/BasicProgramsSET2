import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        if (number < 0) {
            System.out.println(number + " is not an automorphic number.");
        } else {
            long square = number * number;
            long suffix = 1;
            long temp = number;

            while (temp != 0) {
                suffix *= 10;
                temp /= 10;
            }

            if (square % suffix == number) {
                System.out.println(number + " is an automorphic number.");
            } else {
                System.out.println(number + " is not an automorphic number.");
            }
        }

        scanner.close();
    }
}
