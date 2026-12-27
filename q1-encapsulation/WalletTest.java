// Name: Elwina Gmah | Student ID: 22488314 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit of 6000: " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit of -50: " + wallet1.deposit(-50.0));
        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(100.0, "9999"));
        System.out.println("Valid withdraw of 1000: " + wallet1.withdraw(1000.0, "1234"));
        System.out.println("Transfer 500 to Kwame: " + wallet1.transfer(wallet2, 500.0, "1234"));
        System.out.println("Withdraw larger than balance: " + wallet1.withdraw(5000.0, "1234"));
        System.out.println("Withdraw breaking daily limit: " + wallet1.withdraw(4000.0, "1234"));
        System.out.println("Change PIN: " + wallet1.changePin("1234", "5678"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
