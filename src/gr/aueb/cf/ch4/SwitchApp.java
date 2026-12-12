package gr.aueb.cf.ch4;

import java.util.Scanner;

/**
 * prints a menu of options to user who gives an answer and then prints this answer
 */
public class SwitchApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option = 0;

        while(true){
            System.out.println("1. Εισαγωγη\n2. Διαγραφή\n3. Ενημέρωση\n4. Αναζήτηση\n5. Έξοδος");
            option = sc.nextInt();

            if (option==5){
                System.out.println("Έξοδος");
                break;
            }
            switch(option){
                case 2:
                    System.out.println("εδωσεσ Διαγραφή");
                    break;

                case 3:
                    System.out.println("εδωσεσ Ενημέρωση");
                    break;
                case 4:
                    System.out.println("εδωσεσ Αναζήτηση");
                    break;

                case 1:
                    System.out.println("εδωσεσ Εισαγωγη");
                    break;
                default:
                    System.out.println("μη εγκυρη τιμη");
                    break;
            }

        }

    }
}


