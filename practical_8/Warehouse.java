import java.util.HashMap;
import java.util.Map;
public class Warehouse {
    private final Map<String, Integer> inventory = new HashMap<>();
    public void addStock(String item, int qty) 
    {
        inventory.put(item, inventory.getOrDefault(item, 0) + qty);
    }
    public void issue(String item, int qty) throws OutOfStockException, InvalidQuantityException 
    {
        if (qty <= 0) 
        {
            throw new InvalidQuantityException("Requested quantity (" + qty + ") must be greater than zero.");
        }
        int available = inventory.getOrDefault(item, 0);
        if (qty > available) 
        {
            int shortfall = qty - available;
            throw new OutOfStockException(item, shortfall);
        }
        inventory.put(item, available - qty);
        System.out.println("Successfully issued " + qty + " of '" + item + "'. Remaining: " + (available - qty));
    }
}