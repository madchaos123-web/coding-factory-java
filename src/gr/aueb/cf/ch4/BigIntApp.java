package gr.aueb.cf.ch4;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * υπολογιζει το base^power για big integers
 */
public class BigIntApp {

    static void main() {

        Scanner sc = new Scanner(System.in);
        BigInteger base =  BigInteger.ZERO;
        BigInteger power = BigInteger.ZERO;
        BigInteger result = BigInteger.ONE;

        System.out.println("give base and power");

        base =  sc.nextBigInteger();
        power = sc.nextBigInteger();

        for (int i = 1; i<=power.intValue(); i++) {
            result = result.multiply(base);
        }
        System.out.println(result);
    }



}
