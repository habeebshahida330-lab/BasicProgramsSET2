public class DuplicateElements {
    public static void main(String[] args) {
        int[] numbers = {4, 3, 2, 4, 5, 3, 6, 2, 7};
        java.util.ArrayList<Integer> duplicates = new java.util.ArrayList<>();

        for (int i = 0; i < numbers.length; i++) {
            boolean alreadyAdded = false;
            for (Integer value : duplicates) {
                if (value == numbers[i]) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (!alreadyAdded) {
                int count = 0;
                for (int number : numbers) {
                    if (number == numbers[i]) {
                        count++;
                    }
                }
                if (count > 1) {
                    duplicates.add(numbers[i]);
                }
            }
        }

        System.out.println("Array: " + java.util.Arrays.toString(numbers));
        System.out.println("Duplicate elements: " + duplicates);
    }
}
