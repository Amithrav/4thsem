
public class SecureBankAccount {

    // Private data → hidden from outside world
    private String accountHolderName;
    private String accountPassword;
    private double balance;
    // Constructor
    public SecureBankAccount(String name, String password) {

        this.accountHolderName = name;
        this.accountPassword = password;
        this.balance = 1000.0; // Initial balance
    }

    // Getter method
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    // Secure password update
    public void changePassword(String oldPass, String newPass) {

        if (this.accountPassword.equals(oldPass)) {

            if (newPass.length() >= 6) {

                this.accountPassword = newPass;

                System.out.println("✅ Password changed successfully.");

            } else {

                System.out.println("❌ New password must contain at least 6 characters.");
            }

        } else {

            System.out.println("❌ Incorrect old password.");
        }
    }

    // Deposit money safely
    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            System.out.println("✅ Rs." + amount + " deposited successfully.");

        } else {

            System.out.println("❌ Invalid deposit amount.");
        }
    }

    // Withdraw money safely
    public void withdraw(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            System.out.println("✅ Rs." + amount + " withdrawn successfully.");

        } else {

            System.out.println("❌ Insufficient balance.");
        }
    }

    public static void main(String[] args) {

        SecureBankAccount myAccount = new SecureBankAccount("Aditya", "bank123");

        System.out.println("--- 🏦 SECURE BANK ACCOUNT SYSTEM ---");

        // Wrong password attempt
        myAccount.changePassword("wrongpass", "newpass");

        // Correct password attempt
        myAccount.changePassword("bank123", "secure789");

        // Banking operations
        myAccount.deposit(500);

        myAccount.withdraw(300);

        myAccount.withdraw(5000);

        // Display final details
        System.out.println("\nAccount Holder: "
                + myAccount.getAccountHolderName());

        System.out.println("Final Balance: Rs."
                + myAccount.getBalance());

        System.out.println("\n💡 CONCLUSION:");
        System.out.println("Encapsulation protects sensitive bank data.");
    }
}