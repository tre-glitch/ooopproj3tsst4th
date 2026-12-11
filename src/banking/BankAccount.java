package banking;

public class BankAccount {
    // 1. Private fields (encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 2. Default constructor
    public BankAccount() {
        this.accountNumber = "NOT SET";
        this.accountHolder = "NOT SET";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 3. Parameterised constructor (with validation)
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Account number cannot be empty");
        if (accountHolder == null || accountHolder.isBlank())
            throw new IllegalArgumentException("Account holder cannot be empty");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Initial balance cannot be negative");
        validateAccountType(accountType);

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    // 4. Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    // 5. Setters (only where it makes sense)
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank())
            throw new IllegalArgumentException("Account holder cannot be empty");
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        validateAccountType(accountType);
        this.accountType = accountType;
    }

    // 6. Deposit
    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    // 7. Withdraw
    public void withdraw(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Withdrawal must be positive");
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient funds");
        balance -= amount;
    }

    // 8. Display
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type:   " + accountType);
        System.out.println("Balance:        " + balance);
        System.out.println("--------------------------");
    }

    // Helper to avoid repeating the account type check
    private void validateAccountType(String type) {
        if (type == null ||
            !(type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current")))
            throw new IllegalArgumentException("Account type must be Savings or Current");
    }
}