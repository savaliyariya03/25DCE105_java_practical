public class Triangle extends Shape{
    private double base;
    private double height;
    public Triangle(double abse, double height)
    {
        this.base = base;
        this.height = height;
    }
    @Override 
    public double area()
    {
        return 0.5*base*height;
    }
    @Override 
    public String toString()
    {
        return "Tringle(b=" + base + ", h=" + height + ")";
    }
}
