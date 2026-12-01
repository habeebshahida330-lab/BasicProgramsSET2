import java.util.Scanner;

public class PrintSquares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = scanner.nextInt();

        System.out.println("Squares from 1 to " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.println(i + " squared = " + (i * i));
        }

        scanner.close();
    }
}
