//Calculate final amount after GST
//Formula: Final Amount = Price + GST Amount

import java.util.Scanner;
public class CalculateGst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter price:");
        double price = sc.nextDouble();

        System.out.println("Enter GST percentage:");
        double gstPercentage=sc.nextDouble();

        double gstAmount= price*gstPercentage/100;
        double finalAmount=price+gstAmount;
        System.out.println("GST Amount:"+gstAmount);
        System.out.println("Final Amount:"+finalAmount);
    }
    
}
