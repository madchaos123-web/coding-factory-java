package gr.aueb.cf.ch4;

/**
 * For demo
 */
public class ForApp {

    static void main() {

        int sum = 0;
        int mul = 1;

        for (int i  = 1; i <=100; i+=2) {
            sum += i;
            mul *= i;
        }
    }
}
