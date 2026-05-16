import java.util.ArrayList;
import java.util.List;

/* Shared capability */
interface Refundable {
    void processRefund(double amount);
}

/* Abstract blueprint for all payment endpoints */
abstract class PaymentMethod {
    protected String id;
    protected String name;

    PaymentMethod(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract boolean authorize(double amount);

    public abstract void execute(double amount);

    public void showStatus() {
        System.out.println("PaymentMethod: " + name + " [" + id + "]");
    }
}

/* Credit Card processor (card transactions) */
class CreditCardProcessor extends PaymentMethod implements Refundable {
    private double limit;
    private double spent;

    CreditCardProcessor(String id, String name, double limit) {
        super(id, name);
        this.limit = limit;
        this.spent = 0;
    }

    @Override
    public boolean authorize(double amount) {
        return (spent + amount) <= limit;
    }

    @Override
    public void execute(double amount) {
        spent += amount;
        System.out.printf("[Card] Approved Rs.%.2f. Spent=Rs.%.2f, Limit=Rs.%.2f%n", amount, spent, limit);
    }

    @Override
    public void processRefund(double amount) {
        spent -= amount;
        System.out.printf("[Card] Refund Rs.%.2f processed. Spent now=Rs.%.2f%n", amount, spent);
    }
}

/* NetTransaction processor (online payments / crypto-like) */
class NetProcessor extends PaymentMethod {
    private double balance; // balance in INR for simplicity
    private final boolean instant; // indicates if payment is instant or requires settlement

    NetProcessor(String id, String name, double balance, boolean instant) {
        super(id, name);
        this.balance = balance;
        this.instant = instant;
    }

    @Override
    public boolean authorize(double amount) {
        // Online gateways may allow 'pre-authorization' or require balance
        return instant ? (balance >= amount) : true; // if not instant, always allow (simulated)
    }

    @Override
    public void execute(double amount) {
        if (instant) {
            balance -= amount;
            System.out.printf("[Net] Instant payment Rs.%.2f sent. Remaining balance Rs.%.2f%n", amount, balance);
        } else {
            System.out.printf("[Net] Payment Rs.%.2f queued for settlement (non-instant).%n", amount);
        }
    }
}

/* ATM processor: withdraw/deposit via ATM network */
class ATMProcessor extends PaymentMethod implements Refundable {
    private double cashBalance; // account balance
    private final double dailyLimit;

    ATMProcessor(String id, String name, double initialBalance, double dailyLimit) {
        super(id, name);
        this.cashBalance = initialBalance;
        this.dailyLimit = dailyLimit;
    }

    @Override
    public boolean authorize(double amount) {
        // ATM authorizes if amount <= dailyLimit and sufficient balance
        return amount <= dailyLimit && amount <= cashBalance;
    }

    @Override
    public void execute(double amount) {
        cashBalance -= amount;
        System.out.printf("[ATM] Dispensed Rs.%.2f. New balance Rs.%.2f%n", amount, cashBalance);
    }

    @Override
    public void processRefund(double amount) {
        cashBalance += amount;
        System.out.printf("[ATM] Refund Rs.%.2f credited. New balance Rs.%.2f%n", amount, cashBalance);
    }
}

/* A Transaction wrapper describing a specific transaction request */
class Transaction {
    enum Type {
        CARD, NET, ATM
    }

    private final Type type;
    private final PaymentMethod method;
    private final double amount;

    Transaction(Type type, PaymentMethod method, double amount) {
        this.type = type;
        this.method = method;
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public double getAmount() {
        return amount;
    }

    public Type getType() {
        return type;
    }
}

/* Hub that processes a list of transactions polymorphically */
class PaymentHub {
    private final List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    public void processAll() {
        System.out.println("\n=== Processing Transactions ===");
        for (Transaction tx : transactions) {
            PaymentMethod pm = tx.getMethod();
            double amt = tx.getAmount();
            System.out.printf("\nTransaction type: %s, Amount: Rs.%.2f, Using: %s [%s]%n",
                    tx.getType(), amt, pm.name, pm.id);
            pm.showStatus();

            if (pm.authorize(amt)) {
                pm.execute(amt);
                if (pm instanceof Refundable) {
                    System.out.println(" -> This method supports refunds.");
                } else {
                    System.out.println(" -> No refunds supported for this method.");
                }
            } else {
                System.out.println(" -> Authorization failed.");
            }
            System.out.println("------------------------------");
        }
    }
}

/*
 * Demo: build processors, create transactions (card, net, atm), and process
 * them
 */
public class PaymentSystemDemo {
    public static void main(String[] args) {
        // Create processors
        CreditCardProcessor visa = new CreditCardProcessor("CC-001", "VISA Gold", 100000);
        NetProcessor paypal = new NetProcessor("NET-001", "PayOnline", 20000, true);
        NetProcessor deferredGateway = new NetProcessor("NET-002", "DeferredPay", 0, false);
        ATMProcessor atmAcc = new ATMProcessor("ATM-100", "Local ATM Account", 15000, 10000);

        // Create hub and transactions
        PaymentHub hub = new PaymentHub();
        hub.addTransaction(new Transaction(Transaction.Type.CARD, visa, 7500)); // card transaction
        hub.addTransaction(new Transaction(Transaction.Type.NET, paypal, 5000)); // net instant
        hub.addTransaction(new Transaction(Transaction.Type.NET, deferredGateway, 8000));// net deferred
        hub.addTransaction(new Transaction(Transaction.Type.ATM, atmAcc, 3000)); // atm withdrawal
        hub.addTransaction(new Transaction(Transaction.Type.ATM, atmAcc, 12000)); // atm over daily limit -> fail

        // Process all transactions
        hub.processAll();

        // Demonstrate refund on refundable types
        System.out.println("\n=== Demonstrating Refunds (where supported) ===");
        if (visa instanceof Refundable)
            ((Refundable) visa).processRefund(750.0);
        if (atmAcc instanceof Refundable)
            ((Refundable) atmAcc).processRefund(300.0);
    }
}