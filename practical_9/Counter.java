public class Counter {
    private int count = 0;
    public void incrementUnsync() 
    {
        count++;
    }
    public synchronized void incrementSync() 
    {
        count++;
    }
    public int getCount() 
    {
        return count;
    }
    public void reset() 
    {
        count = 0;
    }
}