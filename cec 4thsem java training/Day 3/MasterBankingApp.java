/**
 * MASTER DEMO: Part 3 - Execution
 * Demonstrating Encapsulation and Inheritance together.
 */
public class MasterBankingApp {
    public static void main(String[] args) {
        System.out.println("========= 🏦 PARVAM MASTER BANKING SYSTEM 🏦 =========");

        // 1. Create a regular account (Encapsulation check)
        BankAccountSafe basicAcc = new BankAccountSafe("BAS-001", "Rahul", 1000);
        System.out.println("\n--- Basic Account Operations ---");
        basicAcc.deposit(500);
        basicAcc.withdraw(2000); // Should fail (insufficient)
        basicAcc.withdraw(300); // Should pass

        // 2. Create a savings account (Inheritance check)
        SavingsAccount savings = new SavingsAccount("SAV-999", "Anjali", 5000, 4.5);
        System.out.println("\n--- Savings Account Operations ---");
        savings.deposit(1000);
        savings.addInterest(); // Unique feature

        System.out.println("\nFinal Balance for " + savings.getHolderName() + ": Rs." + savings.getBalance());
        System.out.println("======================================================");
    }
}
