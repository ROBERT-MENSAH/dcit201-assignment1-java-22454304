// Name: Robert Mensah | ID: 22454304 | Q1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Mensah", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000.0));
        System.out.println("Invalid deposit: " + ama.deposit(-100.0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(800.0, "1234"));
        System.out.println("Successful transfer: " + ama.transfer(kojo, 500.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100.0, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Withdrawal over balance: " + ama.withdraw(10000.0, "1234"));

        ama.deposit(2000.0);
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(5000.0, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Wrong old PIN: " + ama.changePin("1234", "9999"));
        System.out.println("Invalid new PIN: " + ama.changePin("4321", "12"));
        try {
            new MoMoWallet("Bad Phone", "123456789", "1111");
            System.out.println("Invalid phone: NOT caught");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12");
            System.out.println("Invalid PIN: NOT caught");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid PIN caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
