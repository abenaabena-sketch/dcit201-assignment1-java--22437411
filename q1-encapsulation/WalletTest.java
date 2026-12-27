
// Name: Esther Donkor
// Student ID: 23437411
// Question: 1

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Esther Donkor", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Ama Mensah", "0559876543", "5678");

        System.out.println("MOBILE MONEY WALLET TEST");
        System.out.println("------------------------");

        // Test valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(10000));

        // Test invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(0));

        // Test withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // Test successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        // Test transfer
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));

        // Test withdrawal larger than balance
        System.out.println("Large withdrawal: " + wallet1.withdraw(20000, "1234"));

        // Test daily withdrawal limit
        System.out.println("Daily limit test: " + wallet1.withdraw(4000, "1234"));

        // Test PIN change
        System.out.println("PIN change: " + wallet1.changePin("1234", "4321"));

        // Test invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet("John", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        // Print final wallet details
        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());
    }
}
