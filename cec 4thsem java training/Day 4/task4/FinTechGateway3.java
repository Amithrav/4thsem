package task4;

// ============================================
// SINGLE FILE: FinTechGateway.java
// ============================================

// ============================================
// INTERFACE — Encryptable with DEFAULT method
// ============================================
interface Encryptable {

    // Abstract methods — MUST be implemented
    void encryptData();

    void decryptData();

    // ✅ Task 4.3 — DEFAULT method (Java 8+)
    // Has a body — subclass can use OR override
    default void showSecurityLevel() {
        System.out.println("  Security    : Standard Encryption");
        System.out.println("  Standard    : " + ENCRYPTION_STANDARD);
        System.out.println("  Strength    : " + ENCRYPTION_STRENGTH + "-bit");
    }

    // Interface constants
    String ENCRYPTION_STANDARD = "AES-256";
    int ENCRYPTION_STRENGTH = 256;
}

// ============================================
// CLASS 1 — CreditCard
// ❌ Does NOT override showSecurityLevel()
// Uses DEFAULT behavior
// ============================================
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

    @Override
    public void encryptData() {
        System.out.println("  [CreditCard] Encrypting...");
        System.out.println("  Card No   : " + maskCard(cardNumber));
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : ***");
        System.out.println("  Status    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [CreditCard] Decrypting...");
        System.out.println("  Card No   : " + cardNumber);
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : " + cvv);
        System.out.println("  Status    : ✅ DECRYPTED");
    }

    // ❌ No override of showSecurityLevel()
    // → uses DEFAULT: "Standard Encryption"

    private String maskCard(String card) {
        return "****-****-****-"
                + card.substring(card.length() - 4);
    }
}

// ============================================
// CLASS 2 — UserAccount
// ✅ OVERRIDES showSecurityLevel()
// Uses CUSTOM HIGH security behavior
// ============================================
class UserAccount implements Encryptable {

    String userId;
    String username;
    String email;
    String password;
    String role;

    public UserAccount(String userId,
            String username,
            String email,
            String password,
            String role) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    @Override
    public void encryptData() {
        System.out.println("  [UserAccount] Encrypting...");
        System.out.println("  User ID   : " + maskUserId(userId));
        System.out.println("  Username  : " + username);
        System.out.println("  Email     : " + maskEmail(email));
        System.out.println("  Password  : " + maskPassword(password));
        System.out.println("  Role      : " + role);
        System.out.println("  Status    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [UserAccount] Decrypting...");
        System.out.println("  User ID   : " + userId);
        System.out.println("  Username  : " + username);
        System.out.println("  Email     : " + email);
        System.out.println("  Password  : " + password);
        System.out.println("  Role      : " + role);
        System.out.println("  Status    : ✅ DECRYPTED");
    }

    // ✅ OVERRIDES default showSecurityLevel()
    // Admin accounts need higher security level
    @Override
    public void showSecurityLevel() {
        System.out.println("  Security    : HIGH Encryption");
        System.out.println("  Standard    : " + ENCRYPTION_STANDARD
                + " + Multi-Factor Auth");
        System.out.println("  Strength    : " + ENCRYPTION_STRENGTH
                + "-bit + Salted Hash");
        System.out.println("  Role-Based  : " + role + " Access Control");
    }

    private String maskUserId(String id) {
        return "USR-****-" + id.substring(id.length() - 4);
    }

    private String maskEmail(String email) {
        int atIndex = email.indexOf("@");
        return email.substring(0, 2)
                + "****"
                + email.substring(atIndex);
    }

    private String maskPassword(String password) {
        return "*".repeat(password.length());
    }
}

// ============================================
// CLASS 3 — MedicalRecord
// ✅ OVERRIDES showSecurityLevel()
// Medical data needs MAXIMUM security
// ============================================
class MedicalRecord implements Encryptable {

    String patientId;
    String patientName;
    String diagnosis;
    String prescription;

    public MedicalRecord(String patientId,
            String patientName,
            String diagnosis,
            String prescription) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
    }

    @Override
    public void encryptData() {
        System.out.println("  [MedicalRecord] Encrypting...");
        System.out.println("  Patient ID    : " + maskId(patientId));
        System.out.println("  Patient Name  : " + patientName);
        System.out.println("  Diagnosis     : *** CONFIDENTIAL ***");
        System.out.println("  Prescription  : *** CONFIDENTIAL ***");
        System.out.println("  Status        : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [MedicalRecord] Decrypting...");
        System.out.println("  Patient ID    : " + patientId);
        System.out.println("  Patient Name  : " + patientName);
        System.out.println("  Diagnosis     : " + diagnosis);
        System.out.println("  Prescription  : " + prescription);
        System.out.println("  Status        : ✅ DECRYPTED");
    }

    // ✅ OVERRIDES default showSecurityLevel()
    // Medical records need MAXIMUM security (HIPAA compliance)
    @Override
    public void showSecurityLevel() {
        System.out.println("  Security    : MAXIMUM Encryption");
        System.out.println("  Standard    : " + ENCRYPTION_STANDARD
                + " + HIPAA Compliant");
        System.out.println("  Strength    : " + ENCRYPTION_STRENGTH
                + "-bit + End-to-End");
        System.out.println("  Compliance  : HIPAA / HL7 FHIR");
    }

    private String maskId(String id) {
        return "MED-****-" + id.substring(id.length() - 4);
    }
}

// ============================================
// CLASS 4 — BasicTransaction
// ❌ Does NOT override showSecurityLevel()
// Uses DEFAULT behavior just like CreditCard
// ============================================
class BasicTransaction implements Encryptable {

    String txnId;
    double amount;

    public BasicTransaction(String txnId, double amount) {
        this.txnId = txnId;
        this.amount = amount;
    }

    @Override
    public void encryptData() {
        System.out.println("  [BasicTransaction] Encrypting...");
        System.out.println("  Txn ID    : ****" + txnId.substring(txnId.length() - 4));
        System.out.println("  Amount    : ₹**.**");
        System.out.println("  Status    : ✅ ENCRYPTED");
    }

    @Override
    public void decryptData() {
        System.out.println("  [BasicTransaction] Decrypting...");
        System.out.println("  Txn ID    : " + txnId);
        System.out.println("  Amount    : ₹" + amount);
        System.out.println("  Status    : ✅ DECRYPTED");
    }

    // ❌ No override of showSecurityLevel()
    // → uses DEFAULT: "Standard Encryption"
}

// --------------------------------------------
// Main class
// --------------------------------------------
public class FinTechGateway3 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   FINTECH GATEWAY - TASK 4.3            ");
        System.out.println("   Interface Default Method — Java 8+     ");
        System.out.println("==========================================\n");

        // All 4 classes
        Encryptable[] encryptables = {
                new CreditCard("9876543210987654",
                        "Priya Patel", "12/27", 456),
                new UserAccount("USR20240001", "arjun_sharma",
                        "arjun@email.com",
                        "SecurePass@123", "ADMIN"),
                new MedicalRecord("MED20240001", "Rahul Verma",
                        "Type-2 Diabetes", "Metformin 500mg"),
                new BasicTransaction("TXN20240001", 15000.00)
        };

        // ✅ Show Security Level — Default vs Overridden
        System.out.println("==========================================");
        System.out.println("     SECURITY LEVELS — ALL CLASSES       ");
        System.out.println("==========================================\n");

        String[] classNames = {
                "CreditCard      (DEFAULT  — not overridden)",
                "UserAccount     (OVERRIDDEN — HIGH security)",
                "MedicalRecord   (OVERRIDDEN — MAX security) ",
                "BasicTransaction(DEFAULT  — not overridden)"
        };

        for (int i = 0; i < encryptables.length; i++) {
            System.out.println("--- " + classNames[i] + " ---");
            encryptables[i].showSecurityLevel();
            System.out.println();
        }

        // ✅ Encrypt all
        System.out.println("==========================================");
        System.out.println("        ENCRYPTING — ALL CLASSES         ");
        System.out.println("==========================================\n");

        for (Encryptable e : encryptables) {
            System.out.println("------------------------------------------");
            e.encryptData();
            System.out.println();
        }

        // ✅ Summary Table
        System.out.println("==========================================");
        System.out.println("   DEFAULT vs OVERRIDDEN — SUMMARY       ");
        System.out.println("==========================================");
        System.out.printf("  %-20s %-12s %-20s%n",
                "Class", "Override?", "Security Level");
        System.out.println("  ------------------------------------------");
        System.out.printf("  %-20s %-12s %-20s%n",
                "CreditCard", "❌ NO", "Standard Encryption");
        System.out.printf("  %-20s %-12s %-20s%n",
                "UserAccount", "✅ YES", "HIGH Encryption");
        System.out.printf("  %-20s %-12s %-20s%n",
                "MedicalRecord", "✅ YES", "MAXIMUM Encryption");
        System.out.printf("  %-20s %-12s %-20s%n",
                "BasicTransaction", "❌ NO", "Standard Encryption");
        System.out.println("==========================================");
    }
}