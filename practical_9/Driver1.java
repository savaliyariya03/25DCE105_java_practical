public class Driver1 {
    static class TicketSystem {
        private int seatsLeft;
        private int successfulBookings = 0;
        public TicketSystem(int totalSeats) 
        {
            this.seatsLeft = totalSeats;
        }
        public boolean bookUnsync(String customerName) 
        {
            if (seatsLeft > 0) 
            {
                try { Thread.sleep(20); } catch (InterruptedException ignored) {}
                seatsLeft--;
                successfulBookings++;
                System.out.println(customerName + " successfully booked a seat. Seats left: " + seatsLeft);
                return true;
            }
            return false;
        }
        public synchronized boolean bookSync(String customerName) 
        {
            if (seatsLeft > 0) 
            {
                try { Thread.sleep(20); } catch (InterruptedException ignored) {}
                seatsLeft--;
                successfulBookings++;
                System.out.println(customerName + " successfully booked a seat. Seats left: " + seatsLeft);
                return true;
            }
            return false;
        }
        public int getSuccessfulBookings() 
        {
            return successfulBookings;
        }
        public int getSeatsLeft() 
        {
            return seatsLeft;
        }
    }
    public static void main(String[] args) throws InterruptedException 
    {
        final int TOTAL_SEATS = 5;
        final int NUM_CUSTOMERS = 10;
        System.out.println("--- 1. Booking WITHOUT Synchronization ---");
        TicketSystem unsafeSystem = new TicketSystem(TOTAL_SEATS);
        Thread[] unsafeThreads = new Thread[NUM_CUSTOMERS];
        for (int i = 0; i < NUM_CUSTOMERS; i++) 
        {
            final String name = "User-" + (i + 1);
            unsafeThreads[i] = new Thread(() -> unsafeSystem.bookUnsync(name));
            unsafeThreads[i].start();
        }
        for (Thread t : unsafeThreads) 
        {
            t.join();
        }
        System.out.println("Available Seats     : " + TOTAL_SEATS);
        System.out.println("Successful Bookings : " + unsafeSystem.getSuccessfulBookings());
        System.out.println("Final Seats Left    : " + unsafeSystem.getSeatsLeft());
        if (unsafeSystem.getSuccessfulBookings() > TOTAL_SEATS || unsafeSystem.getSeatsLeft() < 0) 
        {
            System.out.println("Outcome: OVERSELLING OCCURRED!\n");
        }
        System.out.println("\n--- 2. Booking WITH Synchronization ---");
        TicketSystem safeSystem = new TicketSystem(TOTAL_SEATS);
        Thread[] safeThreads = new Thread[NUM_CUSTOMERS];
        for (int i = 0; i < NUM_CUSTOMERS; i++) 
        {
            final String name = "User-" + (i + 1);
            safeThreads[i] = new Thread(() -> {
                boolean booked = safeSystem.bookSync(name);
                if (!booked) 
                {
                    System.out.println(name + " failed to book. Sold out!");
                }
            });
            safeThreads[i].start();
        }
        for (Thread t : safeThreads) 
        {
            t.join();
        }
        System.out.println("\nAvailable Seats     : " + TOTAL_SEATS);
        System.out.println("Successful Bookings : " + safeSystem.getSuccessfulBookings());
        System.out.println("Final Seats Left    : " + safeSystem.getSeatsLeft());
        System.out.println("Outcome: Exactly " + safeSystem.getSuccessfulBookings() + " booked safely.");
    }
}