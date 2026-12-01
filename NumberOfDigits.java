//Identify number of digits
import java.util.Scanner;
public class NumberOfDigits {
    


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

        if (n < 10)
            System.out.println("One-digit number");
        else if (n < 100)
            System.out.println("Two-digit number");
        else if (n < 1000)
            System.out.println("Three-digit number");
        else
            System.out.println("More than three digits");
    }

}
