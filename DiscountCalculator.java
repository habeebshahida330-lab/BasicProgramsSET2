//calculate total bill after discount
import java.util.Scanner;

class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bill amount: ");
        double bill = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();

        double discountAmount = bill * discount / 100;
        double total = bill - discountAmount;

        System.out.println("Discount: " + discountAmount);
        System.out.println("Final Bill: " + total);
    }
}