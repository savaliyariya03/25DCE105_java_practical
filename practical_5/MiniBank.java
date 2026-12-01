record BankInfo(String name, String branch){}
public class MiniBank{
    public static void main(String[] args) {
        BankInfo bank = new BankInfo("MiniBank Central", "Main Branch");
        System.out.println("Welcome to " + bank.name() + " (" + bank.branch() + ")");
        Account[] accounts = new Account[]{
            new SavingsAccount("Riya", 10000, 1000),
            new CurrentAccount("Nidhi", 5000,10000),
            new FixedDepositAccount("Palsi", 50000)
        };
        System.out.println("\n--- Account Overview & Polymorphism ---");
        for(Account acc : accounts)
        {
            System.out.printf("%s -> Interest Rtae: %.1f%%%n", acc, acc.interestRate());
            if(acc instanceof CurrentAccount ca)
            {
                System.out.println("[Notice: Overdraft facility enabled up to Rs. " + ca.getOverdraftLimit() + "]");
            }
        }
        System.out.println("\n--- Testing Withdraw Rules ---");
        boolean saWithdraw = accounts[0].withdraw(9500);
        System.out.println("Riya withdraw 9500Rs. (Min balance 1000Rs.): " + saWithdraw + " | Balance: " + accounts[0].getBalance() + "Rs.");
        boolean caWithdraw = accounts[1].withdraw(12000);
        System.out.println("Nidhi withdraws 12000Rs. (Overdraft 10000Rs.): " + caWithdraw + " | Balance: " + accounts[1].getBalance() + "Rs.");
        boolean fdWithdraw = accounts[2].withdraw(5000);
        System.out.println("Palsi withdraw 5000Rs. from FD: " + fdWithdraw + " | Balance: " + accounts[2].getBalance() + "Rs.");
    }
}