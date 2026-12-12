package gr.aueb.cf.ch6;

import java.util.Arrays;

/**
 * we add number 1 to a big number in form of array
 */
public class AddOneApp {
    public static void main(String[] args) {
        int[] arr = {9,9,9,8,9};

        System.out.println(Arrays.toString(addoneapp(arr)));


    }

    static int[] addoneapp(int[] arr){
        int[] arrplus1 = new int[arr.length+1];
        int keep = 1;
        int sum = 0;

        for (int i = arr.length-1; i >= 0; i--) {
            sum = arr[i] + keep;
            if (sum%10!=0){
                arrplus1[i+1] =sum;
                keep = 0;
            } else {
                keep = 1;
                arrplus1[i+1] = 0;
                arrplus1[i] = (arr[i]+1)/10;
            }
        }

        return arrplus1;
    }
}
