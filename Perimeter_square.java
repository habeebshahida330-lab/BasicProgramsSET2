//Perimeter of a square
//Formula: Perimeter = 4 × side

import java.util.Scanner;
public class Perimeter_square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter side:");
        double side=sc.nextDouble();

        double perimeter=4*side;
        System.out.println("Perimeter:"+perimeter);
    }
    
}
