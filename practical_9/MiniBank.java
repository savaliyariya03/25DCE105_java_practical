public class MiniBank {
    public static void main(String[] args) throws InterruptedException 
    {
        final int NUM_THREADS = 10;
        final int DEPOSITS_PER_THREAD = 1000;
        final long DEPOSIT_AMOUNT = 10;
        final long INITIAL_BALANCE = 0;
        final long EXPECTED_TOTAL = INITIAL_BALANCE + (NUM_THREADS * DEPOSITS_PER_THREAD * DEPOSIT_AMOUNT);
        System.out.println("  MiniBank — Multi-Threading & Synchronization   ");
        System.out.println("\n--- RUN 1: Unsynchronized Concurrent Deposits ---");
        Account unsafeAccount = new Account("Alice", INITIAL_BALANCE);
        Thread[] unsyncThreads = new Thread[NUM_THREADS];
        for (int i = 0; i < NUM_THREADS; i++) 
        {
            AccountWorker worker = new AccountWorker(unsafeAccount, DEPOSITS_PER_THREAD, DEPOSIT_AMOUNT, false);
            unsyncThreads[i] = new Thread(worker, "UnsyncThread-" + (i + 1));
            unsyncThreads[i].start();
        }
        for (Thread t : unsyncThreads) 
        {
            t.join();
        }
        System.out.println("\n[Unsynchronized Result]");
        System.out.println("Expected Balance: ₹" + EXPECTED_TOTAL);
        System.out.println("Actual Balance  : ₹" + unsafeAccount.getBalance());
        System.out.println("Status          : " + (unsafeAccount.getBalance() != EXPECTED_TOTAL ? "FAIL (Balance corrupted by race condition)" : "Matched"));
        System.out.println("\n-------------------------------------------------");
        System.out.println("--- RUN 2: Synchronized Thread-Safe Deposits ---");
        Account safeAccount = new Account("Alice", INITIAL_BALANCE);
        Thread[] syncThreads = new Thread[NUM_THREADS];
        for (int i = 0; i < NUM_THREADS; i++) 
        {
            AccountWorker worker = new AccountWorker(safeAccount, DEPOSITS_PER_THREAD, DEPOSIT_AMOUNT, true);
            syncThreads[i] = new Thread(worker, "SyncThread-" + (i + 1));
            syncThreads[i].start();
        }
        for (Thread t : syncThreads) 
        {
            t.join();
        }
        System.out.println("\n[Synchronized Result]");
        System.out.println("Expected Balance: ₹" + EXPECTED_TOTAL);
        System.out.println("Actual Balance  : ₹" + safeAccount.getBalance());
        System.out.println("Status          : " + (safeAccount.getBalance() == EXPECTED_TOTAL ? "SUCCESS (Exact match, thread-safe!)" : "Failed"));
    }
}