package gr.aueb.cf.ch8;

import java.util.Scanner;

public class BankApp {
    static double balance;

    static void main() {
        Scanner sc = new Scanner(System.in);
        double amount;

        try {
            System.out.print("Enter amount to balance: ");
            amount = sc.nextDouble();
            deposit(amount);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }

    }

    public static void deposit(double amount) throws Exception {
        try {
            if (amount < 0) throw new Exception("amount cant be negative");
            balance += amount;
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;
    }

    }
}
