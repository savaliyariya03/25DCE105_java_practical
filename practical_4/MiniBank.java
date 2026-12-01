public class MiniBank {
    public static void main(String[] args) {
        System.out.println("--- Validation Tests ---");
        System.out.println("Mobile (9876543210): " + Validator.isValidMobile("9876543210"));
        System.out.println("Mobile (12345): " + Validator.isValidMobile("12345"));

        System.out.println("Email (user@bank.com): " + Validator.isValidEmail("user@bank.com"));
        System.out.println("Email (invalid-email): " + Validator.isValidEmail("invalid-email"));

        System.out.println("PAN (ABCDE1234F): " + Validator.isValidPan("ABCDE1234F"));
        System.out.println("PAN (12345ABCDE): " + Validator.isValidPan("12345ABCDE"));

        System.out.println("IFSC (SBIN0001234): " + Validator.isValidIfsc("SBIN0001234"));
        System.out.println("IFSC (SBIN1234): " + Validator.isValidIfsc("SBIN1234"));

        System.out.println("\n--- Command Parsing Test ---");
        String sampleCommand = "DEPOSIT AC0001 500";
        System.out.println("Input line: \"" + sampleCommand + "\"");
        Command cmd = CommandParser.parse(sampleCommand);
        if(cmd != null)
        {
            System.out.println("Parsed Command Parts:");
            System.out.println(" - Type: " + cmd.type());
            System.out.println(" - Account Number: " + cmd.accountNumber());
            System.out.println(" - Amount: " + cmd.amount());
        }
        else
        {
            System.out.println("\n--- Statement Formatter Test ---");
            Account acc = new Account("Riya",7500);
            System.out.println("StatementFormatter.buildStatement(acc)");
        }
    }
}
