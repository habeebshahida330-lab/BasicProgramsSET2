public class CommonElements {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 5};
        int[] second = {3, 4, 6, 7, 8, 3};
        java.util.ArrayList<Integer> common = new java.util.ArrayList<>();

        for (int value : first) {
            boolean existsInSecond = false;
            for (int other : second) {
                if (value == other) {
                    existsInSecond = true;
                    break;
                }
            }

            if (existsInSecond && !common.contains(value)) {
                common.add(value);
            }
        }

        System.out.println("First array: " + java.util.Arrays.toString(first));
        System.out.println("Second array: " + java.util.Arrays.toString(second));
        System.out.println("Common elements: " + common);
    }
}
