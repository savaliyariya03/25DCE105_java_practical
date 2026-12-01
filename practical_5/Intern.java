public class Intern extends Employee{
    private double stipend;
    public Intern(String id, String name, double stipend)
    {
        super(id,name);
        this.stipend = stipend;
    }
    @Override 
    public double monthlySalary()
    {
        return stipend;
    }
}
