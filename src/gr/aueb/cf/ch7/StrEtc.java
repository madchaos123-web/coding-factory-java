package gr.aueb.cf.ch7;

import com.sun.source.tree.ConstantCaseLabelTree;

/**
 * More String uses
 */
public class StrEtc {

    static void main() {

        //Split
        String s1 = "coding is good";
        String[] tokens = s1.split(" ");

        for (String token : tokens) {
            System.out.println(token);
        }

        //Concat

        String s2 = "     coding is good";
        String s3 = "coding is not good";
        String s4 = s2 + s3;
        String s5 = s2.concat(s3);

        System.out.println(s5);
        System.out.println(s4);

        //Replace

        String s6 = s2.replace('o','d');
        System.out.println(s6);

        //Format

        char row = 'A';
        int col = 12;

        String seat = String.format("%c%d",row,col);
        System.out.println(seat);

        //Trim
        String s7 = s2.trim();
        System.out.println(s7);

        //ToLower - ToUpper
        //toLowerCase, toUpperCase

        boolean areEqual = s2.toLowerCase().equals(s7.toLowerCase());


    }
}
