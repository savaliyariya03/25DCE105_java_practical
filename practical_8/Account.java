import java.util.Objects;
public abstract class Account {
    private final String accountNumber;
    private String ownerName;
    protected long balance;
    private boolean active;
    private static int accountCounter = 0;
    private static String generateAccountNumber() 
    {
        accountCounter++;
        return String.format("AC%04d", accountCounter);
    }
    public Account(String ownerName, long balance) 
    {
        this.accountNumber = generateAccountNumber();
        this.ownerName = ownerName;
        this.balance = balance;
        this.active = true;
    }
    public abstract double interestRate();
    public abstract boolean canWithdraw(long amount);
    public abstract long calculateShortfall(long amount);
    public void deposit(long amount) throws InvalidAmountException 
    {
        if (amount <= 0) 
        {
            throw new InvalidAmountException("Deposit amount (₹" + amount + ") must be greater than zero.");
        }
        this.balance += amount;
    }
    public void withdraw(long amount) throws InsufficientFundsException, InvalidAmountException 
    {
        if (amount <= 0) 
        {
            throw new InvalidAmountException("Withdrawal amount (₹" + amount + ") must be greater than zero.");
        }
        if (!canWithdraw(amount)) 
        {
            long shortfall = calculateShortfall(amount);
            throw new InsufficientFundsException(
                "Insufficient funds in " + accountNumber + " to withdraw ₹" + amount, 
                shortfall
            );
        }
        this.balance -= amount;
    }
    public void transfer(Account to, long amount) throws BankException 
    {
        if (to == null) 
        {
            throw new AccountNotFoundException("Destination account does not exist.");
        }
        System.out.println("\n[Transfer Start] Attempting transfer of ₹" + amount + " from " + accountNumber + " to " + to.getAccountNumber());
        try 
        {
            this.withdraw(amount);
            to.deposit(amount);
            System.out.println("[Transfer Success] ₹" + amount + " transferred successfully.");
        } 
        catch (BankException e) 
        {
            System.out.println("[Transfer Failed] Reason: " + e.getMessage());
            throw e;
        } 
        finally 
        {
            System.out.println("[Transfer Log] Balances after operation -> Source (" + accountNumber + "): " + this.balance + " Rs. | Destination (" + to.getAccountNumber() + "): " + to.getBalance() + " Rs.");
        }
    }
    public String getAccountNumber() 
    {
        return accountNumber;
    }
    public String getOwnerName() 
    {
        return ownerName;
    }
    public long getBalance() 
    {
        return balance;
    }
    public boolean isActive() 
    {
        return active;
    }
    @Override
    public String toString() 
    {
        return getClass().getSimpleName() + "[Number=" + accountNumber + ", Owner=" + ownerName + ", Balance=" + balance + " Rs.]";
    }
    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account other = (Account) o;
        return Objects.equals(this.accountNumber, other.accountNumber);
    }
    @Override
    public int hashCode() 
    {
        return Objects.hash(accountNumber);
    }
}