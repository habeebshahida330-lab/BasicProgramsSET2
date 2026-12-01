public class PositiveAverage {
    public static void main(String[] args) {
        int[] numbers = {12, -5, 8, 0, 20, -3, 15};

        int sum = 0;
        int count = 0;
        for (int number : numbers) {
            if (number > 0) {
                sum += number;
                count++;
            }
        }

        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        if (count == 0) {
            System.out.println("Average of positive numbers: 0.0");
        } else {
            double average = (double) sum / count;
            System.out.println("Average of positive numbers: " + average);
        }
    }
}
