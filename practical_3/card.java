import java.util.Objects;
public class card {
    private String rank,suit;
    public card(String rank, String suit)
    {
        this.rank = rank;
        this.suit = suit;
    }
    @Override
    public String toString() 
    {
        return rank + " of " + suit;
    }
    @Override
    public boolean equals(Object o) 
    {
        if (this == o) 
        {
            return true;
        }
        if (!(o instanceof card)) 
        {
            return false;
        }
        card other = (card) o;
        return Objects.equals(rank, other.rank) && Objects.equals(suit, other.suit);
    }
    @Override
    public int hashCode() 
    {
        return Objects.hash(rank, suit);
    }
}
