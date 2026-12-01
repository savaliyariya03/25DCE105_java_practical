public class Fan implements Switchable{
    private boolean running = false;
    @Override 
    public void on()
    {
        running = true;
        System.out.println("Fan turned ON.");
    }
    @Override 
    public void off()
    {
        running = false;
        System.out.println("Fan turned OFF.");
    }
    public boolean isRunning()
    {
        return running;
    }
    @Override 
    public String toString()
    {
        return "Celling Fan";
    }
}
