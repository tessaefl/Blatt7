package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {

        int[] a = { 2, 7, 1, 9 };
        int[] b = { 2, 7, 1, 9 };
        int start = 2;
        int end = 4;

        System.out.print("Result: " + Arrays.toString(change(a, b, start, end)));

    }

    public static int[] change(int[] a, int[] b, int start, int end) {

        if (end > start && !Arrays.equals(a, b)) {
            return Arrays.copyOfRange(a, 0, a.length);
        }

        if (end > start && Arrays.equals(a, b)) {
            Arrays.sort(a);
            return Arrays.copyOfRange(a, start, end);
        }

        if (end <= start) {
            return new int[0];
        }
        return new int[0];
    }

}
