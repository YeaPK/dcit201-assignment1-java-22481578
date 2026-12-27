// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 1: Encapsulation (Mobile Money Wallet) - test program

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Ama deposits 8000 (expect true): " + ama.deposit(8000));
        System.out.println("Ama deposits -50 (expect false): " + ama.deposit(-50));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Wrong PIN (expect false): " + ama.withdraw(100, "9999"));
        System.out.println("Amount of 0 (expect false): " + ama.withdraw(0, "1234"));
        System.out.println("Ama withdraws 500 (expect true): " + ama.withdraw(500, "1234"));

        System.out.println("\n--- Transfers ---");
        System.out.println("Ama sends Kofi 1000 (expect true): " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Ama sends to herself (expect false): " + ama.transfer(ama, 100, "1234"));
        System.out.println("Ama sends to null (expect false): " + ama.transfer(null, 100, "1234"));

        System.out.println("\n--- More than the balance ---");
        // Kofi has 1000. 2000 is under the daily limit, so only the balance rule fails
        System.out.println("Kofi withdraws 2000 (expect false): " + kofi.withdraw(2000, "4321"));

        System.out.println("\n--- Daily limit ---");
        // Ama has 6500, so the balance is enough, but 1500 + 4000 is above 5000
        System.out.println("Ama withdraws 4000 (expect false): " + ama.withdraw(4000, "1234"));

        System.out.println("\n--- PIN change ---");
        System.out.println("Wrong old PIN (expect false): " + ama.changePin("0000", "5678"));
        System.out.println("New PIN too short (expect false): " + ama.changePin("1234", "56"));
        System.out.println("Correct change (expect true): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN (expect false): " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw with new PIN (expect true): " + ama.withdraw(100, "5678"));

        System.out.println("\n--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Owusu", "0551112222", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
