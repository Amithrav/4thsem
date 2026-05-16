// ============================================
// SINGLE FILE: FinTechGateway.java
// ============================================

package task4;

// ============================================
// INTERFACE — Encryptable (Pure Capability)
// ============================================
interface Encryptable {

    // Pure capability — NO body
    void encryptData();

    void decryptData();

    // Interface constants
    String ENCRYPTION_STANDARD = "AES-256";
    int ENCRYPTION_STRENGTH = 256;
}

// ============================================
// PAYMENT RELATED CLASS — CreditCard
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

    // ✅ Contract fulfilled — encryptData()
    @Override
    public void encryptData() {
        System.out.println("  [CreditCard] Encrypting...");
        System.out.println("  Card No   : " + maskCard(cardNumber));
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : ***");
        System.out.println("  Standard  : " + ENCRYPTION_STANDARD);
        System.out.println("  Status    : ✅ ENCRYPTED");
    }

    // ✅ Contract fulfilled — decryptData()
    @Override
    public void decryptData() {
        System.out.println("  [CreditCard] Decrypting...");
        System.out.println("  Card No   : " + cardNumber);
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : " + cvv);
        System.out.println("  Status    : ✅ DECRYPTED");
    }

    public void displayInfo() {
        System.out.println("  Card No   : " + cardNumber);
        System.out.println("  Holder    : " + cardHolder);
        System.out.println("  Expiry    : " + expiryDate);
        System.out.println("  CVV       : " + cvv);
    }

    private String maskCard(String card) {
        return "****-****-****-"
                + card.substring(card.length() - 4);
    }
}

// ============================================
// NON-PAYMENT UNRELATED CLASS — UserAccount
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

    // ✅ Contract fulfilled — encryptData()
    @Override
    public void encryptData() {
        System.out.println("  [UserAccount] Encrypting...");
        System.out.println("  User ID   : " + maskUserId(userId));
        System.out.println("  Username  : " + username);
        System.out.println("  Email     : " + maskEmail(email));
        System.out.println("  Password  : " + maskPassword(password));
        System.out.println("  Role      : " + role);
        System.out.println("  Standard  : " + ENCRYPTION_STANDARD);
        System.out.println("  Status    : ✅ ENCRYPTED");
    }

    // ✅ Contract fulfilled — decryptData()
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

    public void displayInfo() {
        System.out.println("  User ID   : " + userId);
        System.out.println("  Username  : " + username);
        System.out.println("  Email     : " + email);
        System.out.println("  Password  : " + password);
        System.out.println("  Role      : " + role);
    }

    // Helpers - mask sensitive data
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
// ANOTHER UNRELATED CLASS — MedicalRecord
// (Bonus: shows ANY class can be Encryptable)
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

    // ✅ Contract fulfilled — encryptData()
    @Override
    public void encryptData() {
        System.out.println("  [MedicalRecord] Encrypting...");
        System.out.println("  Patient ID    : " + maskId(patientId));
        System.out.println("  Patient Name  : " + patientName);
        System.out.println("  Diagnosis     : *** CONFIDENTIAL ***");
        System.out.println("  Prescription  : *** CONFIDENTIAL ***");
        System.out.println("  Standard      : " + ENCRYPTION_STANDARD);
        System.out.println("  Status        : ✅ ENCRYPTED");
    }

    // ✅ Contract fulfilled — decryptData()
    @Override
    public void decryptData() {
        System.out.println("  [MedicalRecord] Decrypting...");
        System.out.println("  Patient ID    : " + patientId);
        System.out.println("  Patient Name  : " + patientName);
        System.out.println("  Diagnosis     : " + diagnosis);
        System.out.println("  Prescription  : " + prescription);
        System.out.println("  Status        : ✅ DECRYPTED");
    }

    public void displayInfo() {
        System.out.println("  Patient ID    : " + patientId);
        System.out.println("  Patient Name  : " + patientName);
        System.out.println("  Diagnosis     : " + diagnosis);
        System.out.println("  Prescription  : " + prescription);
    }

    private String maskId(String id) {
        return "MED-****-" + id.substring(id.length() - 4);
    }
}

// --------------------------------------------

// Main class
public class FinTechGateway2 {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   FINTECH GATEWAY - TASK 4.2            ");
        System.out.println("   Unrelated Classes — Same Interface     ");
        System.out.println("==========================================\n");

        // ✅ Three completely unrelated classes
        CreditCard card = new CreditCard(
                "9876543210987654",
                "Priya Patel",
                "12/27", 456);

        UserAccount user = new UserAccount(
                "USR20240001",
                "arjun_sharma",
                "arjun@email.com",
                "SecurePass@123",
                "ADMIN");

        MedicalRecord record = new MedicalRecord(
                "MED20240001",
                "Rahul Verma",
                "Type-2 Diabetes",
                "Metformin 500mg");

        // ✅ RAW DATA — Before Encryption
        System.out.println("==========================================");
        System.out.println("      RAW DATA — BEFORE ENCRYPTION       ");
        System.out.println("==========================================\n");

        System.out.println("--- CreditCard (Payment Class) ---");
        card.displayInfo();

        System.out.println("\n--- UserAccount (Auth Class) ---");
        user.displayInfo();

        System.out.println("\n--- MedicalRecord (Health Class) ---");
        record.displayInfo();

        // ✅ ENCRYPT — All via interface reference
        System.out.println("\n==========================================");
        System.out.println("      ENCRYPTING — ALL CLASSES           ");
        System.out.println("==========================================\n");

        // Interface reference array — unrelated classes, same interface
        Encryptable[] encryptables = { card, user, record };

        for (Encryptable e : encryptables) {
            System.out.println("------------------------------------------");
            e.encryptData();
            System.out.println();
        }

        // ✅ DECRYPT — All via interface reference
        System.out.println("==========================================");
        System.out.println("      DECRYPTING — ALL CLASSES           ");
        System.out.println("==========================================\n");

        for (Encryptable e : encryptables) {
            System.out.println("------------------------------------------");
            e.decryptData();
            System.out.println();
        }

        // ✅ KEY INSIGHT — Unrelated classes, same interface
        System.out.println("==========================================");
        System.out.println("      KEY INSIGHT — TASK 4.2             ");
        System.out.println("==========================================");
        System.out.println(" Class          | Domain    | Encryptable");
        System.out.println("----------------|-----------|------------");
        System.out.println(" CreditCard     | Payment   | ✅ YES     ");
        System.out.println(" UserAccount    | Auth/User | ✅ YES     ");
        System.out.println(" MedicalRecord  | Health    | ✅ YES     ");
        System.out.println("==========================================");
        System.out.println(" All 3 are UNRELATED but share the SAME  ");
        System.out.println(" Encryptable interface capability!        ");
        System.out.println("==========================================");
    }
}