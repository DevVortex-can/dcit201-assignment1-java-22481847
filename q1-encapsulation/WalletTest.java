public class WalletTest {

    // Student: Frank Atsu Zuh
    // Student ID: 22481847
    // Question 1: Encapsulation

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Frank", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Ama", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("\n1. Valid deposit: "
                + wallet1.deposit(10000));

        // 2. Invalid deposit
        System.out.println("2. Invalid deposit: "
                + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("3. Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("4. Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("5. Successful transfer: "
                + wallet1.transfer(wallet2, 2000, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("6. Withdrawal exceeding balance: "
                + wallet1.withdraw(8000, "1234"));

        // 7. Withdrawal exceeding daily limit
        System.out.println("7. Withdrawal exceeding daily limit: "
                + wallet1.withdraw(2500, "1234"));

        // 8. Change PIN
        System.out.println("8. PIN change: "
                + wallet1.changePin("1234", "4321"));

        // Verify new PIN works
        System.out.println("New PIN verification: "
                + wallet1.withdraw(500, "4321"));

        // 9. Invalid phone number
        try {
            MoMoWallet invalidWallet =
                    new MoMoWallet("Invalid", "123456", "1234");

        } catch (IllegalArgumentException e) {
            System.out.println("9. Invalid phone caught: "
                    + e.getMessage());
        }

        // Final wallet details
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}