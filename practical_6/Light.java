public class Light implements Switchable{
    private boolean glowing = false;
    @Override 
    public void on()
    {
        glowing = true;
        System.out.println("Light turned ON.");
    }
    @Override 
    public void off()
    {
        glowing = false;
        System.out.println("Light turned OFF.");
    }
    public boolean isGlowing()
    {
        return glowing;
    }
    @Override
    public String toString() 
    {
        return "Room Light";
    }
}
