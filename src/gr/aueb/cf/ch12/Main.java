package gr.aueb.cf.ch12;

public class Main {
    public static void main(String[] args) {
        Account account = new Account(1L, "GR1234567890123456789012345", "John", "Doe", "123456789", 1000.0);

        try {
            account.deposit(500.0);
            System.out.println("Deposit successful. New balance: " + account.getBalance());

            account.withdraw(200.0, "12345678");
            System.out.println("Withdrawal successful. New balance: " + account.getBalance());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }






    }

}
