record BankInfo(String name, String branch) {}
public class MiniBank {
    public static void main(String[] args) 
    {
        BankInfo info = new BankInfo("State Bank", "Main Branch");
        System.out.println("Welcome to " + info.name() + " (" + info.branch() + ")");
        Account acc1 = new Account("Riya", 5000);
        Account acc2 = new Account("Nidhi", 2000);
        Account acc3 = new Account("palsi", 7000);
        System.out.println("\n--- Accounts ---");
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);
        System.out.println("\n--- Testing equals() ---");
        System.out.println("acc1.equals(acc2): " + acc1.equals(acc2));
        System.out.println("acc1.equals(acc1): " + acc1.equals(acc1));
        System.out.println("\n--- Type Checking with instanceof ---");
        Object testObj = acc1;
        if (testObj instanceof Account) 
        {
            System.out.println("testObj is an instance of Account.");
        }
        System.out.println("\n--- Testing Customer, Address & Clone ---");
        Customer.Address addr = new Customer.Address("123 College Road", "Anand", "388120");
        Customer cust1 = new Customer("John Doe", "john@example.com", "9876543210", addr);
        Customer clonedCust = cust1.clone();

        System.out.println("Original: " + cust1);
        System.out.println("Cloned:   " + clonedCust);
        System.out.println("Is cloned object a Customer? " + (clonedCust instanceof Customer));
    }
}