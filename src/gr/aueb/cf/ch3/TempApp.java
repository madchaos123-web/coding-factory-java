package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * user gives temp and program gives if temp is above 0 and
 * saves the result in a boolean
 */
public class TempApp {

    static void main() {

        Scanner sc = new Scanner(System.in);
        int temp;
        boolean isTempBelowZero;

        System.out.print("Enter temperature in Celsius: ");
        temp = sc.nextInt();
        isTempBelowZero = (temp < 0);

        System.out.println("temp is below 0 " + isTempBelowZero);

    }
}
