public class RotateLeft {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        if (numbers.length > 1) {
            int first = numbers[0];
            for (int i = 0; i < numbers.length - 1; i++) {
                numbers[i] = numbers[i + 1];
            }
            numbers[numbers.length - 1] = first;
        }

        System.out.println("Array rotated one position to the left: "
                + java.util.Arrays.toString(numbers));
    }
}
