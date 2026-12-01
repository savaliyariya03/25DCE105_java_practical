import java.util.Objects;
public class Account {
    private final String accountNumber;
    private String ownerName;
    private long balance;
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
    }
    public void depositUnsync(long amount) 
    {
        if (amount > 0) 
        {
            long current = this.balance;
            for (int k = 0; k < 100; k++) { Math.sin(k); }
            this.balance = current + amount;
        }
    }
    public synchronized void depositSync(long amount) 
    {
        if (amount > 0) 
        {
            long current = this.balance;
            for (int k = 0; k < 100; k++) { Math.sin(k); }
            this.balance = current + amount;
        }
    }
    public synchronized boolean withdrawSync(long amount) 
    {
        if (amount > 0 && this.balance >= amount) 
        {
            this.balance -= amount;
            return true;
        }
        return false;
    }
    public long getBalance() 
    {
        return balance;
    }
    public String getAccountNumber() 
    {
        return accountNumber;
    }
    public String getOwnerName() 
    {
        return ownerName;
    }
    @Override
    public String toString() 
    {
        return "Account[" + accountNumber + ", " + ownerName + ", Balance=" + balance + " Rs.]";
    }
    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account other = (Account) o;
        return Objects.equals(accountNumber, other.accountNumber);
    }
    @Override
    public int hashCode() 
    {
        return Objects.hash(accountNumber);
    }
}