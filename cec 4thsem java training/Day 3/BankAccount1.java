
public class BankAccount1 {

    // PRIVATE → Hidden bank details
    private String accountHolderName;
    private double balance;

    // PUBLIC → Accessible from anywhere
    public String bankName;

    // PROTECTED → Same package + subclass
    protected String accountType;

    // DEFAULT → Same package only
    String branchName;

    // Constructor
    public BankAccount1(String holderName,
            String bankName,
            String accountType,
            String branchName,
            double balance) {

        this.accountHolderName = holderName;
        this.bankName = bankName;
        this.accountType = accountType;
        this.branchName = branchName;
        this.balance = balance;
    }

    // GETTERS → Read private data safely
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            System.out.println("✅ Rs." + amount
                    + " deposited successfully.");

        } else {

            System.out.println("❌ Invalid amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            System.out.println("✅ Rs." + amount
                    + " withdrawn successfully.");

        } else {

            System.out.println("❌ Insufficient balance.");
        }
    }

    // Display account details
    public void displayAccountInfo() {

        System.out.println("\n🏦 BANK ACCOUNT DETAILS");
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Bank Name      : " + bankName);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Branch Name    : " + branchName);
        System.out.println("Balance        : Rs." + balance);
    }

    public static void main(String[] args) {

        BankAccount1 customer1 = new BankAccount1(
                "AmithRav",
                "HDFC Bank",
                "Savings Account",
                "Bengaluru Branch",
                10000);

        customer1.displayAccountInfo();

        // Banking operations
        customer1.deposit(5000);

        customer1.withdraw(3000);

        customer1.withdraw(20000);

        // Final account details
        customer1.displayAccountInfo();

        System.out.println("\n💡 ACCESS MODIFIERS:");
        System.out.println("public    → accessible everywhere");
        System.out.println("private   → accessible only inside class");
        System.out.println("protected → same package + subclass");
        System.out.println("default   → same package only");
    }
}