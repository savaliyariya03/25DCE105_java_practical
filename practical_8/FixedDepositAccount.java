public class FixedDepositAccount extends Account {
    public FixedDepositAccount(String ownerName, long balance) 
    {
        super(ownerName, balance);
    }
    @Override
    public double interestRate() 
    {
        return 7.0;
    }
    @Override
    public boolean canWithdraw(long amount) 
    {
        return false;
    }
    @Override
    public long calculateShortfall(long amount) 
    {
        return amount;
    }
}