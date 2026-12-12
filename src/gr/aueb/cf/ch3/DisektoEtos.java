package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Find if year is Disekto
 */
public class DisektoEtos {
    static void main() {

        Scanner sc = new Scanner(System.in);
        int year = 0;

        System.out.println("give a year");
        year = sc.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.printf("year %d einai disekto\n", year);
        } else {
            System.out.printf("year %d den einai disekto\n", year);
        }

    }
}