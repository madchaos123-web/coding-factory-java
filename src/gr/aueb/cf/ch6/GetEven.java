package gr.aueb.cf.ch6;

import java.util.Arrays;

public class GetEven {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(Get_Even(arr)));

    }
    public static int[] Get_Even(int[] arr){
        int count = 0;
        int count1 = 0;
        for (int i = 0; i<arr.length; i++){
            if (arr[i]%2==0){
                count++;
            }
        }
        int[] arr2 = new int[count];
        for (int i : arr){
            if (i%2==0){
                arr2[count1] = i;
                count1++;

            }
        }
        return arr2;
    }
}
