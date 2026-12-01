//Total price using quantity and unit price

import java.util.Scanner;
public class TotalPrice {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter quantity:");
        int quantity=sc.nextInt();
        System.out.println("Enter unit price:");
        double unitPrice=sc.nextDouble();

        double totalPrice=quantity*unitPrice;
        System.out.println("Total price:"+totalPrice);

    }
}
