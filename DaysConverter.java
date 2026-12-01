//Convert days into years, weeks and remaining days

import java.util.Scanner;

class DaysConverter {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);

        System.out.print("Enter days: ");
        int days = s.nextInt();

        int years = days / 365;
        int remaining = days % 365;

        int weeks = remaining / 7;
        int remainingDays = remaining % 7;

        System.out.println("Years: " + years);
        System.out.println("Weeks: " + weeks);
        System.out.println("Remaining days: " + remainingDays);
    }
}
