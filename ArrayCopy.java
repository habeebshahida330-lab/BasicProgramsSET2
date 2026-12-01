public class ArrayCopy {
    public static void main(String[] args) {
        int[] source = {11, 22, 33, 44, 55};
        int[] destination = new int[source.length];

        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }

        System.out.println("Source array: " + java.util.Arrays.toString(source));
        System.out.println("Copied array: " + java.util.Arrays.toString(destination));
    }
}
