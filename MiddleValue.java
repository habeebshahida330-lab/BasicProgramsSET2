//Find middle value among three different numbers

import java.util.Scanner;
public class MiddleValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 3 values:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if((a>b && a<c)||(a<b && a>c))
            System.out.println("Middle value is: "+a);
        else if((b>a && b<c)||(b<a && b>c))
            System.out.println("Middle value is: "+b);
        else
            System.out.println("Middle value is: "+c);
    }
}
