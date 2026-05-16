// ============================================
// SINGLE FILE: FinTechGateway.java
// ============================================

package task4;

// ============================================
// INTERFACE — Encryptable
// ============================================
interface Encryptable {

    void encryptData();

    void decryptData();

    default void showSecurityLevel() {
        System.out.println("  Security  : Standard Encryption");
        System.out.println("  Standard  : " + ENCRYPTION_STANDARD);
        System.out.println("  Strength  : " + ENCRYPTION_STRENGTH + "-bit");
    }

    String ENCRYPTION_STANDARD = "AES-256";
    int ENCRYPTION_STRENGTH = 256;
}

// ============================================
// BASE CLASS — PaymentMethod
// ============================================
abstract class PaymentMethod {

    String ownerName;
    double balance;
    String status;

    public PaymentMethod(String ownerName,
            double balance,
            String status) {
        this.ownerName = ownerName;
        this.balance = balance;
        this.status = status;
    }

    public abstract String getPaymentType();

    public void displayInfo() {
        System.out.println("  Type      : " + getPaymentType());
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Balance   : ₹" + balance);
        System.out.println("  Status    : " + status);
    }
}

// ============================================
// CLASS 1 — CreditCard
// ✅ extends PaymentMethod
// ✅ implements Encryptable
// ============================================
class CreditCard extends PaymentMethod
        implements Encryptable {

    String cardNumber;
    String expiryDate;
    int cvv;

    public CreditCard(String ownerName,
            double balance,
            String status,
            String cardNumber,
            String expiryDate,
            int cvv) {
        super(ownerName, balance, status);
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }

    @Override
    public void encryptData() {
        System.out.println("  [CreditCard] Encrypting...");
        System.out.println("  Card No   : " + maskCard(cardNumber));
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : ***");
        System.out.println("  Result    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [CreditCard] Decrypting...");
        System.out.println("  Card No   : " + cardNumber);
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : " + cvv);
        System.out.println("  Result    : ✅ DECRYPTED");
    }

    @Override
    public void showSecurityLevel() {
        System.out.println("  Security  : HIGH — Credit Card Encryption");
        System.out.println("  Standard  : " + ENCRYPTION_STANDARD
                + " + PCI-DSS");
        System.out.println("  Strength  : " + ENCRYPTION_STRENGTH + "-bit");
    }

    private String maskCard(String card) {
        return "****-****-****-"
                + card.substring(card.length() - 4);
    }
}

// ============================================
// CLASS 2 — DebitCard
// ✅ extends PaymentMethod
// ✅ implements Encryptable
// ============================================
class DebitCard extends PaymentMethod
        implements Encryptable {

    String cardNumber;
    String bankName;

    public DebitCard(String ownerName,
            double balance,
            String status,
            String cardNumber,
            String bankName) {
        super(ownerName, balance, status);
        this.cardNumber = cardNumber;
        this.bankName = bankName;
    }

    @Override
    public String getPaymentType() {
        return "Debit Card";
    }

    @Override
    public void encryptData() {
        System.out.println("  [DebitCard] Encrypting...");
        System.out.println("  Card No   : " + maskCard(cardNumber));
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Bank      : " + bankName);
        System.out.println("  Result    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [DebitCard] Decrypting...");
        System.out.println("  Card No   : " + cardNumber);
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Bank      : " + bankName);
        System.out.println("  Result    : ✅ DECRYPTED");
    }

    private String maskCard(String card) {
        return "****-****-****-"
                + card.substring(card.length() - 4);
    }
}

// ============================================
// CLASS 3 — CashPayment
// ✅ extends PaymentMethod
// ❌ does NOT implement Encryptable
// Cash cannot be encrypted
// ============================================
class CashPayment extends PaymentMethod {

    String currency;

    public CashPayment(String ownerName,
            double balance,
            String status,
            String currency) {
        super(ownerName, balance, status);
        this.currency = currency;
    }

    @Override
    public String getPaymentType() {
        return "Cash Payment";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Currency  : " + currency);
    }
}

// ============================================
// CLASS 4 — GiftVoucher
// ✅ extends PaymentMethod
// ❌ does NOT implement Encryptable
// Vouchers are public — no encryption needed
// ============================================
class GiftVoucher extends PaymentMethod {

    String voucherCode;
    String expiryDate;

    public GiftVoucher(String ownerName,
            double balance,
            String status,
            String voucherCode,
            String expiryDate) {
        super(ownerName, balance, status);
        this.voucherCode = voucherCode;
        this.expiryDate = expiryDate;
    }

    @Override
    public String getPaymentType() {
        return "Gift Voucher";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Voucher   : " + voucherCode);
        System.out.println("  Expiry    : " + expiryDate);
    }
}

// ============================================
// CLASS 5 — UPIPayment
// ✅ extends PaymentMethod
// ✅ implements Encryptable
// ============================================
class UPIPayment extends PaymentMethod
        implements Encryptable {

    String upiId;
    String bankLinked;

    public UPIPayment(String ownerName,
            double balance,
            String status,
            String upiId,
            String bankLinked) {
        super(ownerName, balance, status);
        this.upiId = upiId;
        this.bankLinked = bankLinked;
    }

    @Override
    public String getPaymentType() {
        return "UPI Payment";
    }

    @Override
    public void encryptData() {
        System.out.println("  [UPIPayment] Encrypting...");
        System.out.println("  UPI ID    : " + maskUPI(upiId));
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Bank      : " + bankLinked);
        System.out.println("  Result    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [UPIPayment] Decrypting...");
        System.out.println("  UPI ID    : " + upiId);
        System.out.println("  Owner     : " + ownerName);
        System.out.println("  Bank      : " + bankLinked);
        System.out.println("  Result    : ✅ DECRYPTED");
    }

    @Override
    public void showSecurityLevel() {
        System.out.println("  Security  : HIGH — UPI Encryption");
        System.out.println("  Standard  : " + ENCRYPTION_STANDARD
                + " + NPCI Compliant");
        System.out.println("  Strength  : " + ENCRYPTION_STRENGTH + "-bit");
    }

    private String maskUPI(String upi) {
        int atIndex = upi.indexOf("@");
        return upi.substring(0, 2)
                + "****"
                + upi.substring(atIndex);
    }
}

// --------------------------------------------
// Main class
// --------------------------------------------
public class FinTechGateway4 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   FINTECH GATEWAY - TASK 4.4            ");
        System.out.println("   Security Audit — instanceof Check      ");
        System.out.println("==========================================\n");

        // ✅ List of PaymentMethod objects
        // Mix of Encryptable and Non-Encryptable
        PaymentMethod[] payments = {
                new CreditCard("Priya Patel", 85000.00, "ACTIVE",
                        "9876543210987654", "12/27", 456),
                new DebitCard("Arjun Sharma", 42000.00, "ACTIVE",
                        "1234567890123456", "SBI Bank"),
                new CashPayment("Rahul Verma", 5000.00, "ACTIVE",
                        "INR"),
                new GiftVoucher("Sneha Reddy", 2000.00, "ACTIVE",
                        "GIFT2024XYZ", "31/12/2024"),
                new UPIPayment("Vikram Singh", 63000.00, "ACTIVE",
                        "vikram@upi", "HDFC Bank")
        };

        // ✅ Display ALL payment methods
        System.out.println("==========================================");
        System.out.println("      ALL PAYMENT METHODS REGISTERED     ");
        System.out.println("==========================================\n");

        for (PaymentMethod p : payments) {
            System.out.println("------------------------------------------");
            p.displayInfo();
        }

        // ✅ SECURITY AUDIT — instanceof check
        System.out.println("\n==========================================");
        System.out.println("      SECURITY AUDIT — SCANNING...       ");
        System.out.println("==========================================\n");

        int encryptCount = 0;
        int nonEncryptCount = 0;

        for (PaymentMethod p : payments) {
            System.out.println("------------------------------------------");
            System.out.println("  Auditing  : " + p.getPaymentType()
                    + " (" + p.ownerName + ")");

            // ✅ Task 4.4 — instanceof check
            if (p instanceof Encryptable) {

                System.out.println("  Encryptable : ✅ YES — Encrypting...");

                // Cast to Encryptable and call methods
                Encryptable e = (Encryptable) p;
                e.showSecurityLevel();
                e.encryptData();
                encryptCount++;

            } else {

                System.out.println("  Encryptable : ❌ NO  — Skipping...");
                System.out.println("  Reason      : "
                        + p.getPaymentType()
                        + " does not support encryption");
                nonEncryptCount++;
            }
            System.out.println();
        }

        // ✅ Audit Summary
        System.out.println("==========================================");
        System.out.println("         SECURITY AUDIT REPORT           ");
        System.out.println("==========================================");
        System.out.printf("  %-20s %-15s %-10s%n",
                "Payment Type", "Owner", "Encrypted?");
        System.out.println("  ------------------------------------------");
        System.out.printf("  %-20s %-15s %-10s%n",
                "Credit Card", "Priya Patel", "✅ YES");
        System.out.printf("  %-20s %-15s %-10s%n",
                "Debit Card", "Arjun Sharma", "✅ YES");
        System.out.printf("  %-20s %-15s %-10s%n",
                "Cash Payment", "Rahul Verma", "❌ NO");
        System.out.printf("  %-20s %-15s %-10s%n",
                "Gift Voucher", "Sneha Reddy", "❌ NO");
        System.out.printf("  %-20s %-15s %-10s%n",
                "UPI Payment", "Vikram Singh", "✅ YES");
        System.out.println("  ------------------------------------------");
        System.out.println("  Total Encrypted     : " + encryptCount);
        System.out.println("  Total Skipped       : " + nonEncryptCount);
        System.out.println("  Total Audited       : " + payments.length);
        System.out.println("==========================================");
    }
}