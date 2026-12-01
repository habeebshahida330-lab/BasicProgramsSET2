//Find remainder

import java.util.Scanner;
public class Remainder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int a=sc.nextInt();
        System.out.println("Enter second number:");
        int b=sc.nextInt();

        if(b!=0){
            int remainder=a%b;
            System.out.println("remainder:"+remainder);
        }else{
            System.out.println("cannot divide by zero");
        }
    }
}
