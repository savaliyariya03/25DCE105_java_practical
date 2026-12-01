import java.util.Objects;
public abstract class Account implements Transactable, InterestBearing {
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
    public abstract boolean canWithdraw(long amount);
    @Override
    public void deposit(long amount) 
    {
        if (amount > 0) 
        {
            this.balance += amount;
        }
    }
    @Override
    public boolean withdraw(long amount) 
    {
        if (amount > 0 && canWithdraw(amount)) 
        {
            this.balance -= amount;
            return true;
        }
        return false;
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
        return getClass().getSimpleName() + "[Number=" + accountNumber + ", Owner=" + ownerName + ", Balance=₹" + balance + "]";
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