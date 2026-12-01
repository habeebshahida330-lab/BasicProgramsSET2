public class ZeroCount {
    public static void main(String[] args) {
        int[] numbers = {4, 0, 7, 0, 0, 9, 2};

        int count = 0;
        for (int number : numbers) {
            if (number == 0) {
                count++;
            }
        }

        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Number of zero elements: " + count);
    }
}
