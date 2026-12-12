package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * user gives base and power and calculates the base^power
 */
public class PowerApp {

    static void main() {

        int i = 1;
        int base;
        int power;
        int result = 1;
        Scanner sc = new Scanner(System.in);

        System.out.println("enter base");
        base = sc.nextInt();

        System.out.println("enter power");
        power = sc.nextInt();

        while (i<=power){
            result *= base;
            i++;
        }

        System.out.printf("%d in %d gives %d", base, power, result);


    }
}
