import java.util.ArrayList;
import java.util.List;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 1000:");

        for (int number = 1; number <= 1000; number++) {
            int original = number;
            int digits = String.valueOf(number).length();
            int sum = 0;

            while (original != 0) {
                int digit = original % 10;
                sum += (int) Math.pow(digit, digits);
                original /= 10;
            }

            if (sum == number) {
                System.out.println(number);
            }
        }
    }
}
