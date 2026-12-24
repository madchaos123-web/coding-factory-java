package gr.aueb.cf.ch14.bankapp;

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
     * @throws NegativeAmountException if the amount is negative
     */
    public void deposit(double amount) throws NegativeAmountException {
        try {
            if (amount < 0) {
                throw new NegativeAmountException("Deposit amount must be positive");
            }
            balance += amount;
        } catch (NegativeAmountException e) {
            System.out.printf("Negative amount=%f is not allowed. %s", amount, e.getMessage());
            throw e;
        }
    }

    /**
     * Withdraws a positive amount from the account balance if the tax number is valid.
     *
     * @param amount    the amount to withdraw
     * @param taxNumber the tax number for validation
     * @throws NegativeAmountException       if the amount is negative
     * @throws InsufficientBalanceException  if the balance is insufficient
     * @throws TaxNumberNotValidException    if the tax number is not valid
     */
    public void withdraw(double amount, String taxNumber) throws NegativeAmountException, InsufficientBalanceException, TaxNumberNotValidException {
        try {
            if (amount < 0) {
                throw new NegativeAmountException("Withdraw amount must be positive");
            }
            if (!isTaxNumberValid(taxNumber)) {
                throw new TaxNumberNotValidException("Invalid tax number\n");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient funds");
            }
            balance -= amount;
        } catch (NegativeAmountException | TaxNumberNotValidException | InsufficientBalanceException e) {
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
