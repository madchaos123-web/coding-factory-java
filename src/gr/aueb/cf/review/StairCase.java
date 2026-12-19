package gr.aueb.cf.review;

import java.util.Scanner;

/**
 * Δημιουργει  mia skala me # right-aligned
 *     #
 *    ##
 *   ###
 *  ####
 */
public class StairCase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("give a number");
        int n = sc.nextInt();
        printStairCase(n);

    }
    public static void printStairCase(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
