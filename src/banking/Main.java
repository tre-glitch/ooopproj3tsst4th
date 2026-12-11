package banking;

public class Main {

    public static void main(String[] args) {
        // Creating objects with constructors
        BankAccount acc1 = new BankAccount("ACC001", "Trevors", "Savings", 5000);
        BankAccount acc2 = new BankAccount("ACC002", "Mary", "Current", 12000);

        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Getters
        System.out.println("Holder of acc1: " + acc1.getAccountHolder());
        System.out.println("Balance of acc2: " + acc2.getBalance());

        // Setter
        acc1.setAccountHolder("Trevors K.");
        System.out.println("Updated holder: " + acc1.getAccountHolder());

        // Valid transactions
        acc1.deposit(2000);
        acc1.withdraw(1500);
        System.out.println("acc1 balance after transactions: " + acc1.getBalance());

        // Invalid transactions
        try {
            acc1.deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            acc2.withdraw(50000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new BankAccount("", "Joe", "Savings", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new BankAccount("ACC003", "Joe", "Savings", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

