/**
 * MASTER DEMO: Part 1 - Encapsulation
 * The base class for all bank accounts.
 */
public class BankAccountSafe {
    // 🔒 Private fields - DATA PROTECTION
    private String accountNumber;
    private String holderName;
    protected double balance; // Protected so child classes can access it directly

    public BankAccountSafe(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        if (initialBalance >= 500) {
            this.balance = initialBalance;
        } else {
            System.out.println("⚠️ Warning: Initial balance must be at least 500. Setting to 0.");
            this.balance = 0;
        }
    }

    // Controlled access via Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Logic with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited: Rs." + amount + " | New Balance: Rs." + balance);
        } else {
            System.out.println("❌ Error: Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawn: Rs." + amount + " | Remaining: Rs." + balance);
        } else {
            System.out.println("❌ Error: Insufficient balance or invalid amount.");
        }
    }
}
