import java.util.Scanner;
record BankInfo(String name, String branch) {}
public class MiniBank {
    enum MenuOption {
        OPEN_ACCOUNT,
        DEPOSIT,
        WITHDRAW,
        TRANSFER,
        EXIT
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankInfo info = new BankInfo("State Bank", "Main Branch");
        System.out.println("Welcome to " + info.name() + " (" + info.branch() + ")");
        int choice = 0;
        while (choice != 5) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. OPEN ACCOUNT");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. TRANSFER");
            System.out.println("5. EXIT");
            System.out.print("Enter choice (1-5): ");
            choice = sc.nextInt();
            MenuOption option = MenuOption.values()[choice - 1];
            String message = switch (option) {
                case OPEN_ACCOUNT -> "Open Account: to be implemented in a later lab.";
                case DEPOSIT      -> "Deposit: to be implemented in a later lab.";
                case WITHDRAW     -> "Withdraw: to be implemented in a later lab.";
                case TRANSFER     -> "Transfer: to be implemented in a later lab.";
                case EXIT         -> "Goodbye! Have a nice day.";
            };
            System.out.println(message);
        }
        sc.close();
    }
}
