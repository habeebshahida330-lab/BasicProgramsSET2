//Percentage of five subject marks
import java.util.Scanner;

public class PercentageOfStudents {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks of five students: ");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();    
        int m4=sc.nextInt();
        int m5=sc.nextInt();

        int total=m1+m2+m3+m4+m5;
        double percentage=total/5;
        System.out.println("Percentage of students: "+percentage);

    }

}
