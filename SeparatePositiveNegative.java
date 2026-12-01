public class SeparatePositiveNegative {
    public static void main(String[] args) {
        int[] numbers = {12, -7, 0, 5, -3, 19, -11, 8};
        int positiveCount = 0;
        int negativeCount = 0;

        for (int number : numbers) {
            if (number > 0) {
                positiveCount++;
            } else if (number < 0) {
                negativeCount++;
            }
        }

        int[] positive = new int[positiveCount];
        int[] negative = new int[negativeCount];
        int positiveIndex = 0;
        int negativeIndex = 0;

        for (int number : numbers) {
            if (number > 0) {
                positive[positiveIndex++] = number;
            } else if (number < 0) {
                negative[negativeIndex++] = number;
            }
        }

        System.out.println("Original array: " + java.util.Arrays.toString(numbers));
        System.out.println("Positive elements: " + java.util.Arrays.toString(positive));
        System.out.println("Negative elements: " + java.util.Arrays.toString(negative));
    }
}
