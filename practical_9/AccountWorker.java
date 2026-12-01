public class AccountWorker implements Runnable {
    private final Account account;
    private final int times;
    private final long amount;
    private final boolean useSynchronized;
    public AccountWorker(Account account, int times, long amount, boolean useSynchronized) 
    {
        this.account = account;
        this.times = times;
        this.amount = amount;
        this.useSynchronized = useSynchronized;
    }
    @Override
    public void run() 
    {
        String threadName = Thread.currentThread().getName();
        System.out.println("[STARTED]  " + threadName + " running " + times + " deposits of ₹" + amount);

        for (int i = 0; i < times; i++) 
        {
            if (useSynchronized) 
            {
                account.depositSync(amount);
            } 
            else 
            {
                account.depositUnsync(amount);
            }
        }
        System.out.println("[FINISHED] " + threadName + " completed.");
    }
}