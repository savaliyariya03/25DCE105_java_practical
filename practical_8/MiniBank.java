public class MiniBank {
    public static void main(String[] args) 
    {
        System.out.println("--- MiniBank — Milestone 1 Checkpoint ---");
        SavingsAccount alice = new SavingsAccount("Alice", 10000, 2000);
        CurrentAccount bob = new CurrentAccount("Bob", 5000, 3000);
        try (BankSession session = new BankSession("Branch Teller #102")) 
        {
            System.out.println("\n--- Test 1: Invalid Deposit ---");
            try 
            {
                alice.deposit(-500);
            } 
            catch (InvalidAmountException e) 
            {
                System.out.println("Caught Expected Error: " + e.getMessage());
            }
            System.out.println("\n--- Test 2: Insufficient Funds ---");
            try 
            {
                alice.withdraw(9500);
            } 
            catch (InsufficientFundsException e) 
            {
                System.out.println("Caught Expected Error: " + e.getMessage());
                System.out.println("Shortfall amount needed: ₹" + e.getShortfall());
            } 
            catch (InvalidAmountException e) 
            {
                System.out.println("Invalid amount: " + e.getMessage());
            }
            System.out.println("\n--- Test 3: Valid Transfer ---");
            try 
            {
                alice.transfer(bob, 3000);
            } 
            catch (BankException e) 
            {
                System.out.println("Transfer failed: " + e.getMessage());
            }
            System.out.println("\n--- Test 4: Transfer to Invalid Account ---");
            try 
            {
                bob.transfer(null, 1000);
            } 
            catch (BankException e) 
            {
                System.out.println("Caught Transfer Error: " + e.getMessage());
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Session Error: " + e.getMessage());
        } 
        finally 
        {
            System.out.println("\n[Global Log] MiniBank demonstration complete.");
        }
    }
}