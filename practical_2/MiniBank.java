record BankInfo(String name, String branch) {}
public class MiniBank {
    public static void main(String[] args) 
    {
        BankInfo info = new BankInfo("State Bank", "Main Branch");
        System.out.println("Welcome to " + info.name() + " (" + info.branch() + ")");
        Account[] account = new Account[3];
        account[0] = new Account("Riya", 5000);
        account[1] = new Account("Nidhi", 2000);
        account[2] = new Account("palsi");
        System.out.println("\n--- Initial Account States ---");
        for(Account acc: account)
        {
            System.out.println("Acc No: " + acc.getAccountNumber() + " | Owner: " + acc.getOwnerName() + " | Balance: " + acc.getBalance() + " Rs.");
        }
        System.out.println("\n--- Performing Transaction ---");
        account[0].deposit(1500);
        System.out.println("Deposited 1500Rs. to " + account[0].getAccountNumber());
        boolean nidhiWithdraw = account[1].withdraw(1000);
        System.out.println("Withdraw 1000Rs. from " + account[1].getAccountNumber() + ": " + nidhiWithdraw);
        boolean palsiWithdraw = account[2].withdraw(500);
        System.out.println("Withdraw 500Rs. from " + account[2].getAccountNumber() + ": " + palsiWithdraw);
        account[2].deposit(3000);
        System.out.println("Deposited 3000Rs. to " + account[2].getAccountNumber());
        System.out.println("\n--- Final Account Balances ---");
        for (Account acc : account) 
        {
            System.out.println("Account: " + acc.getAccountNumber() + " (" + acc.getOwnerName() + ") -> Balance: " + acc.getBalance() + "Rs.");
        }
    }
}