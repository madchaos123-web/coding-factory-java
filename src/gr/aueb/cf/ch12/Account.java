package gr.aueb.cf.ch12;

import java.util.Objects;

public class Account {
    private long id;
    private String iban;
    private String firstname;
    private String lastname;
    private String taxNumber;
    private double balance;

    public Account() {
    }

    public Account(long id, String iban, String firstname, String lastname, String taxNumber, double balance) {
        this.id = id;
        this.iban = iban;
        this.firstname = firstname;
        this.lastname = lastname;
        this.taxNumber = taxNumber;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    //Public API - Contract

    /**
     * Deposits a positive amount to the account balance.
     *
     * @param amount the amount to deposit
     * @throws Exception if the amount is negative
     */
    public void deposit(double amount) throws Exception {
        try {
            if (amount < 0) {
                throw new Exception("Deposit amount must be positive");
            }
            balance += amount;
        } catch (Exception e) {
            System.out.printf("Negative amount=%f is not allowed. %s", amount, e.getMessage());
            throw e;
        }
    }

    /**
     * Withdraws a positive amount from the account balance.
     *
     * @param amount the amount to withdraw
     * @throws Exception if the amount is negative or exceeds the balance
     */
    public void withdraw(double amount, String taxNumber) throws Exception {
        try {
            if (amount < 0) {
                throw new Exception("Withdraw amount must be positive");
            }
            if (!isTaxNumberValid(taxNumber)) {
                throw new Exception("Invalid tax number\n");
            }
            if (amount > balance) {
                throw new Exception("Insufficient funds");
            }
            balance -= amount;
        } catch (Exception e) {
            System.out.printf("Invalid withdraw amount=%f. %s", amount, e.getMessage());
            throw e;
        }
    }

    private  boolean isTaxNumberValid(String taxNumber) {
        // Implement tax number validation logic here
        return this.taxNumber != null && this.taxNumber.equals(taxNumber);
    }
    /**
     * Returns the current account balance.
     */
    public double getAccountBalance(){
        return balance;
    }
}
