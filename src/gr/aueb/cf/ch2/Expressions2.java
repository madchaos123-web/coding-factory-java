package gr.aueb.cf.ch2;

/**
 * Demo on expression syntax
 */

public class Expressions2 {
    static void main() {

        int num1 = 20;
        int num2 = 60;
        int num3 = 25;
        int result = 0;
        int times = 10;
        int counter = 0;
        int rightDigit = 0;
        int leftDigit = 0;

        result = (num1 + 20) * (num2 - 30);
        counter = times++;
        counter = ++times;

        rightDigit = num3 % 10;
        leftDigit = num3 / 10;

        System.out.println("Result is " + result);
        System.out.println("Number of times is " + counter);
        System.out.println("Left digit is " + leftDigit);
        System.out.println("Right digit is " + rightDigit);
    }
}
