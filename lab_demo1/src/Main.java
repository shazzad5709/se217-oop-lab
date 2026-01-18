public class Main {
    public static void main(String[] args) {
        System.out.println("=== BANK ACCOUNT MANAGEMENT SYSTEM ===\n");

        // Object instantiation using different constructors
        System.out.println("--- Creating Accounts ---\n");
        BankAccount account1 = new BankAccount("ACC001", "John Smith", "SAVINGS", 1000.0);
        BankAccount account2 = new BankAccount("ACC002", "Sarah Johnson", "CHECKING", 500.0);
        BankAccount account3 = new BankAccount("ACC003", "Mike Davis", "SAVINGS");

        // Display initial account status
        System.out.println("\n--- Initial Account Status ---\n");
        account1.displayAccountInfo();
        account2.displayAccountInfo();
        account3.displayAccountInfo();

        // Demonstrate deposit operations (message passing)
        System.out.println("\n--- Deposit Operations ---\n");
        account1.deposit(500.0);
        account3.deposit(750.0);

        // Demonstrate withdrawal operations with validation
        System.out.println("\n--- Withdrawal Operations ---\n");
        account2.withdraw(200.0);
        account2.withdraw(500.0); // Should fail - insufficient funds
        account1.withdraw(-50.0);  // Should fail - negative amount

        // Demonstrate transfer between accounts (object interaction)
        System.out.println("\n--- Transfer Operations ---\n");
        account1.transferTo(account2, 300.0);
        account3.transferTo(account1, 1000.0); // Should fail - insufficient funds

        // Display account status after transactions
        System.out.println("\n--- Account Status After Transactions ---\n");
        account1.displayAccountInfo();
        account2.displayAccountInfo();
        account3.displayAccountInfo();

        // Display final account status
        System.out.println("\n--- Final Account Status ---\n");
        account1.displayAccountInfo();
        account3.displayAccountInfo();
    }
}