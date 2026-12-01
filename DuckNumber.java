import java.util.Scanner;

public class DuckNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = scanner.next();

        boolean hasZero = false;

        for (int i = 1; i < number.length(); i++) {
            if (number.charAt(i) == '0') {
                hasZero = true;
                break;
            }
        }

        if (number.matches("\\d+") && !number.startsWith("0") && hasZero) {
            System.out.println(number + " is a duck number.");
        } else {
            System.out.println(number + " is not a duck number.");
        }

        scanner.close();
    }
}
