public class Thermostat {
    private String location;
    private int temperature;
    private static final int min = 16;
    private static final int max = 30;
    private static int activecount = 0;

    public Thermostat(String location, int startTemp)
    {
        this.location = location;
        this.temperature = (startTemp>=min && startTemp<=max) ? startTemp : 22 ;
        activecount++;
    }
    public Thermostat(String location)
    {
        this(location, 22);
    }
    public void raise()
    {
        if(temperature < max)
        {
            temperature+=1;
        }
        else
        {
            System.out.println("Already at maximum (30)");
        }
    }
    public void lower()
    {
        if(temperature > min)
        {
            temperature-=1;
        }
        else
        {
            System.out.println("Already at minimum (16)");
        }
    }
    public int getTemperature()
    {
        return temperature;
    }
    public static int getactivecount()
    {
        return activecount;
    }
    public static void main(String[] args) 
    {
        Thermostat t = new Thermostat("room" , 25);
        Thermostat t1 = new Thermostat("class");

        for (int i = 0; i < 10; i++) 
        {
            t.raise();
            System.out.println("t temp: " + t.getTemperature());
        }
        for (int i = 0; i < 10; i++) 
        {
            t1.lower();
            System.out.println("t1 temp: " + t1.getTemperature());
        }
        System.out.println("Active thermostats: " + Thermostat.getactivecount());
    }
}
