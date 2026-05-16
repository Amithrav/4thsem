// ============================================
// SINGLE FILE: FinTechGateway.java
// ============================================

package task4;

// ============================================
// THE INTERFACE — Pure Capability Contract
// ============================================

interface Encryptable {

    // ✅ Pure capability — NO body, NO implementation
    void encryptData();

    // Interface constants — implicitly public static final
    String ENCRYPTION_STANDARD = "AES-256";
    int ENCRYPTION_STRENGTH = 256;
}

// --------------------------------------------

// Concrete Class 1 - BankAccount (implements Encryptable)
class BankAccount implements Encryptable {

    String accountNumber;
    String accountHolder;
    double balance;

    public BankAccount(String accountNumber,
            String accountHolder,
            double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // ✅ Contract fulfilled — encryptData() implemented
    @Override
    public void encryptData() {
        System.out.println("------------------------------------------");
        System.out.println("  [BankAccount] Encrypting Data...");
        System.out.println("  Standard  : " + Encryptable.ENCRYPTION_STANDARD);
        System.out.println("  Strength  : " + Encryptable.ENCRYPTION_STRENGTH + "-bit");
        System.out.println("  Account   : " + maskData(accountNumber));
        System.out.println("  Holder    : " + accountHolder);
        System.out.println("  Balance   : " + maskBalance(balance));
        System.out.println("  Status    : ✅ ENCRYPTED SUCCESSFULLY");
        System.out.println("------------------------------------------");
    }

    // Helper - mask account number
    private String maskData(String data) {
        return "****-****-****-" + data.substring(data.length() - 4);
    }

    // Helper - mask balance
    private String maskBalance(double balance) {
        return "₹**,**," + String.format("%.2f", balance % 1000);
    }

    public void displayInfo() {
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Holder      : " + accountHolder);
        System.out.println("Balance     : ₹" + balance);
    }
}

// --------------------------------------------

// Concrete Class 2 - CreditCard (implements Encryptable)
class CreditCard implements Encryptable {

    String cardNumber;
    String cardHolder;
    String expiryDate;
    int cvv;

    public CreditCard(String cardNumber,
            String cardHolder,
            String expiryDate,
            int cvv) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    // ✅ Contract fulfilled — encryptData() implemented
    @Override
    public void encryptData() {
        System.out.println("------------------------------------------");
        System.out.println("  [CreditCard] Encrypting Data...");
        System.out.println("  Standard  : " + Encryptable.ENCRYPTION_STANDARD);
        System.out.println("  Strength  : " + Encryptable.ENCRYPTION_STRENGTH + "-bit");
        System.out.println("  Card No   : " + maskCard(cardNumber));
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : ***");
        System.out.println("  Status    : ✅ ENCRYPTED SUCCESSFULLY");
        System.out.println("------------------------------------------");
    }

    // Helper - mask card number
    private String maskCard(String card) {
        return "****-****-****-" + card.substring(card.length() - 4);
    }

    public void displayInfo() {
        System.out.println("Card No     : " + cardNumber);
        System.out.println("Holder      : " + cardHolder);
        System.out.println("Expiry      : " + expiryDate);
        System.out.println("CVV         : " + cvv);
    }
}

// --------------------------------------------

// Concrete Class 3 - Transaction (implements Encryptable)
class Transaction implements Encryptable {

    String transactionId;
    String sender;
    String receiver;
    double amount;
    String status;

    public Transaction(String transactionId,
            String sender,
            String receiver,
            double amount,
            String status) {
        this.transactionId = transactionId;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.status = status;
    }

    // ✅ Contract fulfilled — encryptData() implemented
    @Override
    public void encryptData() {
        System.out.println("------------------------------------------");
        System.out.println("  [Transaction] Encrypting Data...");
        System.out.println("  Standard  : " + Encryptable.ENCRYPTION_STANDARD);
        System.out.println("  Strength  : " + Encryptable.ENCRYPTION_STRENGTH + "-bit");
        System.out.println("  Txn ID    : " + maskTxn(transactionId));
        System.out.println("  Sender    : " + sender);
        System.out.println("  Receiver  : " + receiver);
        System.out.println("  Amount    : ₹" + amount);
        System.out.println("  Status    : ✅ ENCRYPTED SUCCESSFULLY");
        System.out.println("------------------------------------------");
    }

    // Helper - mask transaction ID
    private String maskTxn(String txn) {
        return "TXN-****-****-" + txn.substring(txn.length() - 4);
    }

    public void displayInfo() {
        System.out.println("Txn ID      : " + transactionId);
        System.out.println("Sender      : " + sender);
        System.out.println("Receiver    : " + receiver);
        System.out.println("Amount      : ₹" + amount);
        System.out.println("Status      : " + status);
    }
}

// --------------------------------------------

// Main class
public class FinTechGateway {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   FINTECH GATEWAY - TASK 4.1            ");
        System.out.println("   The Encryption Contract                ");
        System.out.println("==========================================\n");

        // ✅ Instantiate all classes
        BankAccount account = new BankAccount(
                "1234567890123456", "Arjun Sharma", 85000.00);

        CreditCard card = new CreditCard(
                "9876543210987654", "Priya Patel", "12/27", 456);

        Transaction txn = new Transaction(
                "TXN20240001", "Arjun Sharma",
                "Priya Patel", 15000.00, "PENDING");

        // ✅ Display raw info BEFORE encryption
        System.out.println("==========================================");
        System.out.println("        RAW DATA — BEFORE ENCRYPTION     ");
        System.out.println("==========================================\n");

        System.out.println("--- Bank Account ---");
        account.displayInfo();

        System.out.println("\n--- Credit Card ---");
        card.displayInfo();

        System.out.println("\n--- Transaction ---");
        txn.displayInfo();

        // ✅ Encrypt using interface reference
        System.out.println("\n==========================================");
        System.out.println("        ENCRYPTING — ALL DATA            ");
        System.out.println("==========================================\n");

        // Interface reference array — Pure Capability
        Encryptable[] encryptables = { account, card, txn };

        for (Encryptable e : encryptables) {
            e.encryptData();
            System.out.println();
        }

        // ✅ Interface constants
        System.out.println("==========================================");
        System.out.println("        INTERFACE CONSTANTS              ");
        System.out.println("==========================================");
        System.out.println("Encryption Standard : "
                + Encryptable.ENCRYPTION_STANDARD);
        System.out.println("Encryption Strength : "
                + Encryptable.ENCRYPTION_STRENGTH + "-bit");
        System.out.println("==========================================");
    }
}