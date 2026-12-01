public class EvenIndexSum {
    public static void main(String[] args) {
        int[] numbers = {10, 25, 30, 45, 50, 60};

        int sum = 0;
        for (int i = 0; i < numbers.length; i += 2) {
            sum += numbers[i];
        }

        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Sum of elements at even indexes: " + sum);
    }
}
