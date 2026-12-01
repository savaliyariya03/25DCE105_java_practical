import java.util.Objects;
public class point {
    private int x,y;
    public point(int x, int y)
    {
        this.x=x;
        this.y=y;
    }
    @Override
    public String toString()
    {
        return "("+ x +","+ y +")"; 
    }
    @Override
    public boolean equals(Object o)
    {
        if(this == o)
        {
            return true;
        }
        if(!(o instanceof point))
        {
            return false;
        }
        point p = (point)o;
        return x == p.x && y == p.y;
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(x,y);
    }
}
