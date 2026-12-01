public class FullTime extends Employee{
    private double fixedSalary;
    public FullTime(String id, String name, double fixedSalary)
    {
        super(id,name);
        this.fixedSalary = fixedSalary;
    }
    @Override 
    public double monthlySalary()
    {
        return fixedSalary;
    }
}
