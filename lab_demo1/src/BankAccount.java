public class BankAccount {
    String accountNumber;
    String accountHolder;
    double balance;
    final String accountType;
    int transactionCount;

    public BankAccount(
            String accountNumber,
            String accountHolder,
            String accountType,
            double initialDeposit
    ) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType.toUpperCase();
        this.balance = initialDeposit;
        this.transactionCount = 0;

        System.out.println("Account created: " + accountHolder);
    }

    public BankAccount(
            String accountNumber,
            String accountHolderName,
            String accountType
    ) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolderName;
        this.accountType = accountType.toUpperCase();
        this.balance = 0.0;
        this.transactionCount = 0;

        System.out.println("Account created: " + accountHolderName);
    }

    public void deposit(double amount) {
        // Validation: amount must be positive
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive.");
            return;
        }

        balance += amount;
        transactionCount++;
        System.out.println("Deposited $" + amount + " to account " + accountNumber);
        System.out.println("New balance: $" + balance);
    }

    public void withdraw(double amount) {
        // Validation: amount must be positive
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return;
        }

        // Validation: sufficient funds check
        if (amount > balance) {
            System.out.println("Error: Insufficient funds. Current balance: $" + balance);
            return;
        }

        balance -= amount;
        transactionCount++;
        System.out.println("Withdrew $" + amount + " from account " + accountNumber);
        System.out.println("New balance: $" + balance);
    }

    public void transferTo(BankAccount recipient, double amount) {
        // Validation: amount must be positive
        if (amount <= 0) {
            System.out.println("Error: Transfer amount must be positive.");
            return;
        }

        // Validation: sufficient funds
        if (amount > balance) {
            System.out.println("Error: Insufficient funds for transfer. Current balance: $" + balance);
            return;
        }

        this.balance -= amount;
        this.transactionCount++;

        recipient.balance += amount;
        recipient.transactionCount++;

        System.out.println("Transferred $" + amount + " from " + this.accountNumber
                + " to " + recipient.accountNumber);
        System.out.println("Your new balance: $" + this.balance);
    }

    public void displayAccountInfo() {
        System.out.println("======= Account Information =======");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: $" + balance);
        System.out.println("Total Transactions: " + transactionCount);
        System.out.println("===================================");
    }

}
