//Convert minutes into hours and minutes

import java.util.Scanner;
public class ConvertMinutes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter minutes:");
        int minutes=sc.nextInt();

        int hours=minutes/60;
        int remainingMinutes=minutes%60;

        System.out.println("Hours:"+hours);
        System.out.println("Minutes:"+remainingMinutes);
    
}
}