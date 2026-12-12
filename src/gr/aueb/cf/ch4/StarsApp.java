package gr.aueb.cf.ch4;

/**
 *     *
 *    ***
 *   *****
 *  *******
 */
public class StarsApp {
    public static void main(String[] args) {
        int x = 1;

        for (int i=1; i<=4; i++) {

            for (int j = 4 ; j>=i; j-- ) {
                System.out.print(" ");
            }
            for (int j = 1; j <=2*i - 1 ; j++) {
                System.out.print("*");

            }



            System.out.println();
        }
    }
}
