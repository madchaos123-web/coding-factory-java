package gr.aueb.cf.ch6;

public class SelectionSort {

    static void main() {
        int[] arr = new int[] { 10,4,6,3,5,35,35,857656,323,345};
        selectionSort(arr);
        for (int el : arr)
            System.out.println(el);


    }
    static void selectionSort(int[] arr){
            if (arr == null || arr.length == 0)
                return;
            for (int i = 0; i < arr.length - 1; i++) {
                int min = arr[i];
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] < min) {
                        min = arr[j];
                        arr[j] = arr[i];
                        arr[i] = min;
                    }
                }
            }
        }
}
