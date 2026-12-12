package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * calculates sum with a method
 */
public class AddMethodApp {
    public static void main(String[] args) {
        double num1, num2;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number");
        num1 = sc.nextDouble();
        System.out.println("Enter second number");
        num2 = sc.nextDouble();

        System.out.println(add(num1,num2));
    }
    public static double add(double num1,double  num2) {
        System.out.print("sum is ");
        return num1 + num2;
    }
}
