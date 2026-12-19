package gr.aueb.cf.review;

import java.util.Arrays;
import java.util.Scanner;

/**
 * εστω ενας ταξινομημενος πινακας ακεραιων, να επιστραφει η χαμηλη και η υψηλη θεση ενος
 * key που δινεται ως ορισμα. πχ πινακα [1,2,3,3,3,7,8,12,12] και το key ειναι το
 * 3 να επιστρεφει [2,4].
 */
public class LowAndHighIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("give a key");
        int key = sc.nextInt();
        int[] arr = {1,2,3,3,3,7,8,12,12};
        System.out.println(Arrays.toString(getlowandhighindex(key,arr)));
    }
    public static int[] getlowandhighindex(int key, int[] arr) {
        int low = -1;
        int high = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                if (low == -1) {
                    low = i;
                }
                high = i;
            }
        }
        return new int[]{low, high};
    }
}
