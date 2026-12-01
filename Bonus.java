import java.util.Scanner;
public class Bonus {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter experiences in years: ");
        int years = sc.nextInt();
        double bonus ;
        if(years>=10) {
             bonus = salary *20/100;
            System.out.println("Bonus: " + bonus);
        }
            else if(years>=5){
                 bonus = salary *10/100;
                System.out.println("Bonus: " + bonus);
            }
            else{
                 bonus= salary *5/100;
            }
            System.out.println("Bonus: " + bonus);
            System.out.println("Total salary: " + (salary + bonus));

        }
    }

