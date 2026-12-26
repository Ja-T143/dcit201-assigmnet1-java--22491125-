
public class wallettest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("=== Valid deposit ===");
        System.out.println("Deposit 1200 to Ama: " + ama.deposit(1200));

        System.out.println("\n=== Invalid deposit ===");
        System.out.println("Deposit -50 to Ama: " + ama.deposit(-50));
        System.out.println("Deposit 0 to Ama: " + ama.deposit(0));

        System.out.println("\n=== Withdrawal with wrong PIN ===");
        System.out.println("Withdraw 200 with PIN 9999: " + ama.withdraw(200, "9999"));

        System.out.println("\n=== Successful withdrawal ===");
        System.out.println("Withdraw 200 with PIN 1234: " + ama.withdraw(200, "1234"));

        System.out.println("\n=== Transfer between wallets ===");
        System.out.println("Transfer 300 from Ama to Kofi: " + ama.transfer(kofi, 300, "1234"));

        System.out.println("\n=== Withdrawal larger than balance ===");
        System.out.println("Withdraw 5000 from Kofi: " + kofi.withdraw(5000, "4321"));

        System.out.println("\n=== Withdrawal that breaks the daily limit ===");
        System.out.println("Deposit 6000 to Kofi: " + kofi.deposit(6000));
        System.out.println("Withdraw 4000 from Kofi: " + kofi.withdraw(4000, "4321"));
        System.out.println("Withdraw 2000 from Kofi (would exceed 5000 daily): "
                + kofi.withdraw(2000, "4321"));

        System.out.println("\n=== PIN change ===");
        System.out.println("Change Ama PIN 1234 -> 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Change Ama PIN wrong old PIN: " + ama.changePin("0000", "1111"));
        System.out.println("Change Ama PIN to 12 (too short): " + ama.changePin("5678", "12"));

        System.out.println("\n=== Invalid phone number caught ===");
        try {
            new MoMoWallet("Bad User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad User", "1241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Final wallets ===");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
        System.out.println("Ama masked phone: " + ama.getMaskedPhone());
    }
}