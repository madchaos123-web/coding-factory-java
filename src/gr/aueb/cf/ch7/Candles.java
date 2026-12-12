package gr.aueb.cf.ch7;

/**
 * array with candle height
 * find how many candles have the max height
 */
public class Candles {
    static void main() {
        int[] arr = {3,4,5,6,5,4,7,7,8,9,8,7,8,9,9,9};
        System.out.println(maxHeightCandles(arr));


    }

    public static int maxHeightCandles(int[] arr){
        int count = 0;
        int max = arr[0];
        for(int i =1 ; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        for (int el : arr){
            if (el==max)
                count++;
        }
        return count;
    }
}
