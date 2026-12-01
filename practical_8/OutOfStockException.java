public class OutOfStockException extends Exception {
    private final int shortfall;
    public OutOfStockException(String item, int shortfall) 
    {
        super("Not enough stock for '" + item + "'. Shortfall: " + shortfall);
        this.shortfall = shortfall;
    }
    public int getShortfall() 
    {
        return shortfall;
    }
}