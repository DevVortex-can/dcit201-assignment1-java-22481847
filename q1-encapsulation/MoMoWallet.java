import java.util.Locale;

public class MoMoWallet {

    // Student: Frank Atsu Zuh
    // Student ID: 22481847
    // Question 1: Encapsulation

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // Getters
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****"
                + phoneNumber.substring(7);
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount, String pin) {

        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // Transfer money
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }

        return false;
    }

    // Change PIN
    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }

    // Display wallet information
    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "%s (%s): GHS %.2f",
                ownerName,
                getMaskedPhone(),
                balance
        );
    }
}