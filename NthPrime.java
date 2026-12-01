import java.util.Scanner;

public class NthPrime {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("N must be a positive integer.");
        } else {
            int count = 0;

            for (int number = 2; ; number++) {
                if (isPrime(number)) {
                    count++;
                    if (count == n) {
                        System.out.println("The " + n + getOrdinalSuffix(n) + " prime number is " + number);
                        break;
                    }
                }
            }
        }

        scanner.close();
    }

    public static String getOrdinalSuffix(int n) {
        if (n >= 11 && n <= 13) {
            return "th";
        }
        switch (n % 10) {
            case 1:
                return "st";
            case 2:
                return "nd";
            case 3:
                return "rd";
            default:
                return "th";
        }
    }
}
