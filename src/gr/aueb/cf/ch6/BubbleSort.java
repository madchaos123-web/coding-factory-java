package gr.aueb.cf.ch6;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = new int[] { 10,4,6,3,5,35,35,857656,323,345};
        bubbleSort(arr);
        for (int el : arr)
            System.out.println(el);

    }
    static void bubbleSort(int[] arr) {
        int max;
        for ( int i = arr.length - 1; i > 0; i-- ) {
            for ( int j = 0; j < i; j++ ) {
                if ( arr[j] > arr[j+1] ) {
                    max = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = max;
                }
            }
        }
    }
}
