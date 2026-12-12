package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * user adds 1 int from keyboard
 */

public class ScannerApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int  num = 0;

        System.out.println("give a number:");
        num = sc.nextInt();

        System.out.println(num);


    }
}
