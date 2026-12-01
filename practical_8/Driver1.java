public class Driver1 {
    record StockRequest(String item, int qty) {}
    public static void main(String[] args) 
    {
        Warehouse warehouse = new Warehouse();
        warehouse.addStock("Laptops", 10);
        warehouse.addStock("Keyboards", 5);
        StockRequest[] requests = {
            new StockRequest("Laptops", 4),
            new StockRequest("Laptops", -2),      // invalid quantity
            new StockRequest("Keyboards", 8),     // shortfall of 3
            new StockRequest("Monitors", 2),      // not in stock
            new StockRequest("Keyboards", 3)      // succeeds
        };
        System.out.println("--- Processing Stock Requests ---");
        for (StockRequest req : requests) 
        {
            try 
            {
                System.out.println("Request: " + req.qty() + " x " + req.item());
                warehouse.issue(req.item(), req.qty());
            } 
            catch (InvalidQuantityException e) 
            {
                System.out.println("Failed: [InvalidQuantityException] " + e.getMessage());
            } 
            catch (OutOfStockException e) 
            {
                System.out.println("Failed: [OutOfStockException] " + e.getMessage() + " (Needs " + e.getShortfall() + " more)");
            }
            System.out.println("-----------------------------------");
        }
    }
}