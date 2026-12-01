public class MiniBank {
    public static void main(String[] args) 
    {
        System.out.println("--- MiniBank — Annotation & Reflection ---");
        Account invalidAccount = new SavingsAccount("Alice", -1500, 1000);
        Account validAccount = new SavingsAccount("Bob", 5000, 1000);
        System.out.println("\n--- Testing Invalid Account (Negative Balance) ---");
        System.out.println(invalidAccount);
        String[] invalidErrors = AnnotationValidator.validate(invalidAccount);
        if (invalidErrors.length > 0) 
        {
            System.out.println("Validation Errors Found:");
            for (String err : invalidErrors) 
            {
                System.out.println(" -> " + err);
            }
        } 
        else 
        {
            System.out.println("Account is valid.");
        }
        System.out.println("\n--- Testing Valid Account ---");
        System.out.println(validAccount);
        String[] validErrors = AnnotationValidator.validate(validAccount);
        if (validErrors.length == 0) 
        {
            System.out.println("Account is valid. No errors detected.");
        } 
        else 
        {
            for (String err : validErrors) 
            {
                System.out.println(" -> " + err);
            }
        }
    }
}