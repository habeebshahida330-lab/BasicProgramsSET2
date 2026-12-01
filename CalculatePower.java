import java.util.Scanner;

public class CalculatePower {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base: ");
        int base = scanner.nextInt();
        System.out.print("Enter the exponent: ");
        int exponent = scanner.nextInt();

        long result = 1;
        int exponentMagnitude = Math.abs(exponent);

        for (int i = 1; i <= exponentMagnitude; i++) {
            result *= base;
        }

        if (exponent < 0) {
            if (result == 1) {
                System.out.println("Result: 1/" + base);
            } else {
                System.out.println("Result: 1/" + result);
            }
        } else {
            System.out.println("Result: " + result);
        }

        scanner.close();
    }
}
