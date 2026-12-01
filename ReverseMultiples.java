import java.util.Scanner;

public class ReverseMultiples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        System.out.print("Enter N: ");
        int n = scanner.nextInt();

        System.out.println("First " + n + " multiples in reverse order:");
        for (int i = n; i >= 1; i--) {
            System.out.print((number * i) + " ");
        }

        scanner.close();
    }
}
