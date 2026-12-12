package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * finds the factorial of a number
 */
public class FactorialApp {
    static void main() {
        int num;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number you want to find the factorial of");
        num = sc.nextInt();

        System.out.println("factorial of " + num + " is " + factorial(num));
    }

    public static int factorial(int num){
        if (num == 0|| num==1){
            return 1;
        }
        return num*factorial(num-1);
    }
}
