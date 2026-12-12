package gr.aueb.cf.ch7;

import java.util.Scanner;

/**
 * String to int
 */
public class StrTypeCast {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String lexeme;
        int num = 0;

        System.out.println("Enter a number: ");
        lexeme = sc.nextLine();
        num = Integer.parseInt(lexeme);

        System.out.println(num);


    }
}
