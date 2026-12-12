package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Swaps 2 number values
 */
public class SwapApp {
    static int num1 = 0;
    static int num2 = 0;

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the first number");
        num1 = sc.nextInt();
        System.out.println("enter the second number");
        num2 = sc.nextInt();

        System.out.println(num1+" "+ num2);
        swap();
        System.out.println(num1+" "+ num2);
    }

    static void swap() {
        int temp = num1;
        num1 = num2;
        num2 = temp;
    }



}