public class Driver {
    public static void main(String[] args) throws InterruptedException 
    {
        final int NUM_THREADS = 10;
        final int INCREMENTS_PER_THREAD = 10000;
        final int EXPECTED_TOTAL = NUM_THREADS * INCREMENTS_PER_THREAD;
        Counter counter = new Counter();
        System.out.println("--- 1. Running WITHOUT Synchronization ---");
        Thread[] unsyncThreads = new Thread[NUM_THREADS];
        for (int i = 0; i < NUM_THREADS; i++) 
        {
            unsyncThreads[i] = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) 
                {
                    counter.incrementUnsync();
                }
            });
            unsyncThreads[i].start();
        }
        for (Thread t : unsyncThreads) 
        {
            t.join();
        }
        System.out.println("Expected Count : " + EXPECTED_TOTAL);
        System.out.println("Actual Count   : " + counter.getCount());
        System.out.println("Result         : " + (counter.getCount() < EXPECTED_TOTAL ? "RACE CONDITION OCCURRED (Total is too low)" : "Matched"));
        System.out.println("\n--- 2. Running WITH Synchronization ---");
        counter.reset();
        Thread[] syncThreads = new Thread[NUM_THREADS];
        for (int i = 0; i < NUM_THREADS; i++) 
        {
            syncThreads[i] = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) 
                {
                    counter.incrementSync();
                }
            });
            syncThreads[i].start();
        }
        for (Thread t : syncThreads) 
        {
            t.join();
        }
        System.out.println("Expected Count : " + EXPECTED_TOTAL);
        System.out.println("Actual Count   : " + counter.getCount());
        System.out.println("Result         : " + (counter.getCount() == EXPECTED_TOTAL ? "PERFECT MATCH EVERY RUN" : "Failed"));
    }
}