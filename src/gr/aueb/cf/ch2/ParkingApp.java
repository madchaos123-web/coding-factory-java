package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * in a parking first hour costs 2 euros
 * and every other hour costs 1.5 euro
 * user adds hours of parking and program gives the total cost
 */
public class ParkingApp {

    static void main() {

        int hoursOfParking;
        double totalCost;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the hours of parking: ");
        hoursOfParking = sc.nextInt();

        totalCost = (hoursOfParking - 1) * 1.5 + 2;

        System.out.println("Total cost is " + totalCost);






    }
}
