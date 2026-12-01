import java.util.Scanner;

class License {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 18)
            System.out.println("Eligible for driving license");
        else
            System.out.println("Not eligible");
    }
}