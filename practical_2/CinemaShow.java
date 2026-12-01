public class CinemaShow{
    private String title;
    private int seatsAvailable;
    private final int capacity;
    private static int totalBooked=0;

    public CinemaShow(String title, int capacity)
    {
        this.title=title;
        this.capacity=capacity;
        this.seatsAvailable=capacity;
    }
    public CinemaShow(String title)
    {
        this(title, 100);
    }
    public boolean book(int n)
    {
        if(n <= seatsAvailable)
        {
            seatsAvailable -= n;
            totalBooked += n;
            return true;
        }
        else
        {
            return false;
        }
    }
    public void cancel(int n)
    {
        if(n < capacity)
        {
            seatsAvailable += n;
        }
    } 
    public int getseatsAvailable()
    {
        return seatsAvailable;
    }
    public static int getTotalBooked() 
    {
        return totalBooked;
    }
    public static void main(String[] args) {
        CinemaShow show = new CinemaShow("Movie", 50);
        System.out.println("Initial seats available: " + show.getseatsAvailable());
        boolean booked1 = show.book(30);
        System.out.println("Booked 30 seats: " + booked1 + " | Remaining: " + show.getseatsAvailable());
        boolean booked2 = show.book(25);
        System.out.println("Booked 25 seats: " + booked2 + " | Remaining: " + show.getseatsAvailable());
        show.cancel(10);
        System.out.println("Cancelled 10 seats | Remaining: " + show.getseatsAvailable());
        System.out.println("Total booked seats in all shows: " + CinemaShow.getTotalBooked());
    }
}