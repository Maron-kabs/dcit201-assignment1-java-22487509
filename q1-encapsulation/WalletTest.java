// Name: Maron Kabukuor Amenyah
// Student ID: 22487509
// Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0551234567", "4321");

        System.out.println("Valid deposit of 10000: " + ama.deposit(10000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdraw 200, wrong PIN: " + ama.withdraw(200, "9999"));
        System.out.println("Withdraw 200, correct PIN: " + ama.withdraw(200, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Kofi withdraws 1000 (over balance): " + kofi.withdraw(1000, "4321"));

        // Ama has used 500 today, and 500 + 4600 is over 5000
        System.out.println("Ama withdraws 4600 (over daily limit): " + ama.withdraw(4600, "1234"));

        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN, correct old PIN: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Invalid phone was accepted (this is a bug)");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}