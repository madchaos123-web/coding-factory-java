package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * test if a triangle is right
 * user will give 3 angles
 */
public class RightTriangle {
    static void main() {
        double angleA, angleB, angleC;
        Scanner sc = new Scanner(System.in);
        final double EPSILON = 0.00005;

        System.out.println("Enter three points for a triangle");
        angleA = sc.nextDouble();
        angleB = sc.nextDouble();
        angleC = sc.nextDouble();

        if (Math.abs(angleC * angleC - angleB * angleB - angleA * angleA)< EPSILON) {
            System.out.println("The triangle is a right triangle");
        } else {
            System.out.println("The triangle is not a right triangle");
        }


    }
}
