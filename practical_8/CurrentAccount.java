public class CurrentAccount extends Account {
    private long overdraftLimit;
    public CurrentAccount(String ownerName, long balance, long overdraftLimit) 
    {
        super(ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public double interestRate() 
    {
        return 0.0;
    }
    @Override
    public boolean canWithdraw(long amount) 
    {
        return (this.balance - amount) >= -overdraftLimit;
    }
    @Override
    public long calculateShortfall(long amount) 
    {
        long maxPermitted = this.balance + overdraftLimit;
        return amount > maxPermitted ? (amount - maxPermitted) : 0;
    }
    public long getOverdraftLimit() 
    {
        return overdraftLimit;
    }
}