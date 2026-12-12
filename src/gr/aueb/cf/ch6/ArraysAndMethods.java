package gr.aueb.cf.ch6;


/**
 * arrays to methods
 */
public class ArraysAndMethods {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        int low = 3, high = 4;
        test(arr);
        System.out.println();
        test(arr, low, high);
    }

    public static void test(int[] arr) {
        for (int i : arr) {
            System.out.println(i);
        }
    }

    public static void test(int[] arr, int low, int high) {
        for (int i = low; i < high; i++) {
            System.out.println(arr[i]);
        }
    }
}
