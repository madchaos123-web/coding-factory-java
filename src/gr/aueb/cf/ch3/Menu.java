package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * menu epilogwn apo to 1 mexri kai to 5
 * an dwsei o xrhsths kati diaforetiko prepei na emfanizei mhnyma
 * me to 5 kleinei h epanalhch
 */
public class Menu {

    static void main() {

        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("1. Εισαγωγή\n" +
                "2. Διαγραφή\n" +
                "3. Ενημέρωση\n" +
                "4. Αναζήτηση\n" +
                "5. Έξοδος");
        System.out.println("give choice:");

        do {
            choice = sc.nextInt();
            if (choice < 1 || choice > 5) {
            System.out.println("invalid choice give another");
            continue;
            }
            if (choice == 1) {
                System.out.println("εδωσες εισαγωγη");
            }
            if (choice == 2) {
                System.out.println("εδωσες διαγραφη");
            }
            if (choice == 3) {
                System.out.println("εδωσες ενημερωση");
            }
            if (choice == 4) {
                System.out.println("εδωσες αναζητηση");
            }
            if (choice == 5) {
                System.out.println("εδωσες εξοδο αντιο");
            }
        } while (choice != 5);




    }
}
