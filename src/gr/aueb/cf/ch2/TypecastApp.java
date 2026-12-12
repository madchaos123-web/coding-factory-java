package gr.aueb.cf.ch2;

/**
 * Typecast Demo
 */

public class TypecastApp {
    static void main() {
        int myInt = 10;
        long myLong = 20L; //type suffix

        myInt = (int)myLong; //error-prone
        myLong = myInt; // auto typecast

    }
}
