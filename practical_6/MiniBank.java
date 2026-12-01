record BankInfo(String name, String branch) {}
public class MiniBank {
    public static void main(String[] args) 
    {
        BankInfo bank = new BankInfo("MiniBank Central", "Main Branch");
        System.out.println(" Welcome to " + bank.name() + " (" + bank.branch() + ")");
        Account[] accounts = {
            new SavingsAccount("Alice", 20000, 1000),
            new CurrentAccount("Bob Business", 50000, 15000),
            new FixedDepositAccount("Charlie", 100000)
        };
        System.out.println("\n--- Accounts & Default Yearly Interest ---");
        for (Account acc : accounts) 
        {
            System.out.printf("%s | Yearly Interest: ₹%.2f", acc, acc.yearlyInterest());
            if (acc instanceof Premium) 
            {
                System.out.print(" [PREMIUM ACCOUNT]");
            }
            System.out.println();
        }
        WithdrawRule highValueAuditRule = new WithdrawRule() 
        {
            @Override
            public boolean allow(Account account, long amount) 
            {
                return amount <= 25000;
            }
        };
        WithdrawRule positiveBalanceOnlyRule = (account, amount) -> account.getBalance() >= amount;
        System.out.println("\n--- Testing Functional Interface Rules ---");
        System.out.println("High Value Rule allows ₹30000 withdrawal: " + highValueAuditRule.allow(accounts[0], 30000));
        System.out.println("High Value Rule allows ₹10000 withdrawal: " + highValueAuditRule.allow(accounts[0], 10000));
        System.out.println("Positive Balance Rule allows ₹5000 withdrawal: " + positiveBalanceOnlyRule.allow(accounts[0], 5000));
        System.out.println("Positive Balance Rule allows ₹25000 withdrawal: " + positiveBalanceOnlyRule.allow(accounts[0], 25000));
    }
}