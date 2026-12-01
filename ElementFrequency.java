import java.util.Scanner;

public class ElementFrequency {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 10, 30, 40, 20, 10};

        Scanner input = new Scanner(System.in);
        System.out.print("Enter an element to find its frequency: ");
        int target = input.nextInt();

        int frequency = 0;
        for (int number : numbers) {
            if (number == target) {
                frequency++;
            }
        }

        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Frequency of " + target + ": " + frequency);
        input.close();
    }
}
