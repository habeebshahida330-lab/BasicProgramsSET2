//Check valid triangle
//The sum of any two sides must be greater than the third side.

import java.util.Scanner;
public class CheckValidTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three sides of the triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>0 && b>0 && c>0 && a+b>c && a+c>b && b+c>a)
            System.out.println("Valid triangle");
        else
            System.out.println("Invalid triangle");
    }
}
