/**
 * MASTER DEMO: Part 2 - Inheritance
 * A specific type of account that inherits from BankAccountSafe.
 */
public class SavingsAccount extends BankAccountSafe {
    private double interestRate;

    public SavingsAccount(String accNum, String name, double bal, double rate) {
        // 🧬 Call parent constructor using super
        super(accNum, name, bal);
        this.interestRate = rate;
    }

    // 🚀 Unique feature for Savings Account
    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("💰 Interest added: Rs." + interest + " | Current Balance: Rs." + balance);
    }
}
