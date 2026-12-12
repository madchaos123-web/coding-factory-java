package gr.aueb.cf.ch6;

/**
 * Traverse an array.
 */
public class ArrayTraverse {
    static void main() {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        for (int i : arr) {
            System.out.println("value " + i);
        }

        for(int i=0; i < arr.length ; i++){
            System.out.println("index " + i +   ", value " + arr[i]);
        }
    }
}
